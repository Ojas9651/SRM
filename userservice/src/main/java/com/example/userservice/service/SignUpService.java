package com.example.userservice.service;

import com.example.userservice.dto.request.PendingSignUpRedisDto;
import com.example.userservice.dto.request.SignUpRequestDto;
import com.example.userservice.dto.request.VerifyOtpRequestDto;
import com.example.userservice.dto.response.SignUpResponseDto;
import com.example.userservice.entity.Role;
import com.example.userservice.entity.User;
import com.example.userservice.repository.RoleRepository;
import com.example.userservice.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.LocalDateTime;


@Service
public class SignUpService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RedisTemplate<String, PendingSignUpRedisDto> redisTemplate;
    private final EmailService emailService;
    private final RoleRepository roleRepository;

    private final SecureRandom RANDOM_OTP = new SecureRandom();
    private final String REDIS_PREFIX = "signup:otp:";
    private final Duration OTP_TTL = Duration.ofMinutes(5);

    public SignUpService(UserRepository userRepository,
                         PasswordEncoder passwordEncoder,
                         RedisTemplate<String, PendingSignUpRedisDto> redisTemplate,
                         EmailService emailService,
                         RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.redisTemplate = redisTemplate;
        this.emailService = emailService;
        this.roleRepository = roleRepository;
    }

    @Transactional
    public String signUp(SignUpRequestDto request){

        String userEmail = request.getEmail().trim().toLowerCase();
        String userPhoneNo = request.getPhoneNo();
        String userUsername = request.getUsername();

        if(userRepository.findByEmail(userEmail).isPresent()){
            throw new RuntimeException("Email already exists");
        }

        if(userRepository.findByPhoneNo(userPhoneNo).isPresent()){
            throw new RuntimeException("Phone Number already exists");
        }

        if(userRepository.findByUsername(userUsername).isPresent()){
            throw new RuntimeException("Username already exists");
        }

        String rawOtp = String.format("%06d", RANDOM_OTP.nextLong(1_000_000));

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        String encodedOtp = passwordEncoder.encode(rawOtp);

        PendingSignUpRedisDto pendingSignup = new PendingSignUpRedisDto(
                request.getName(),
                userEmail,
                userPhoneNo,
                request.getDob(),
                userUsername,
                encodedPassword,
                encodedOtp,
                0
        );

        String redisKey = REDIS_PREFIX + userEmail;
        redisTemplate.opsForValue().set(redisKey, pendingSignup, OTP_TTL);

        emailService.sendOtpEmail(userEmail, request.getName(), rawOtp);

        return "OTP sent to email : " + userEmail + " ; please verify to sign up";
    }

    @Transactional
    public SignUpResponseDto verifyOtpAndCreateUser(VerifyOtpRequestDto request){
        String userEmail = request.getEmail().trim().toLowerCase();
        String redisKey = REDIS_PREFIX + userEmail;

        PendingSignUpRedisDto pendingSignup = redisTemplate.opsForValue().get(redisKey);

        if(pendingSignup == null) throw new RuntimeException("OTP expired , please sign up again");

        if(pendingSignup.getAttempts() >= 3){
            redisTemplate.delete(redisKey);
            throw new RuntimeException("Too many wrong attempts , please sign up again");
        }

        if(!passwordEncoder.matches(request.getOtp(), pendingSignup.getOtpHash())){
            pendingSignup.setAttempts(pendingSignup.getAttempts() + 1);
            Long remainingSeconds = redisTemplate.getExpire(redisKey);
            if(remainingSeconds != null && remainingSeconds > 0){
                redisTemplate.opsForValue().set(redisKey, pendingSignup, Duration.ofSeconds(remainingSeconds));
            }
            throw new RuntimeException("Invalid OTP : Attempts left : " + (3 - pendingSignup.getAttempts()));
        }

        Role role = roleRepository.findByRole("ROLE_USER").orElseThrow(() -> new RuntimeException("Role not found"));

        User user = new User();
        user.setRole(role);
        user.setDob(pendingSignup.getDob());
        user.setName(pendingSignup.getName());
        user.setEmail(pendingSignup.getEmail());
        user.setPassword(pendingSignup.getEncodedPassword());
        user.setBanned(false);
        user.setPhoneNo(pendingSignup.getPhoneNo());
        user.setSoftDeleted(false);
        user.setUsername(pendingSignup.getUsername());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);

        System.out.println("User Saved successfully");

        return SignUpResponseDto.response(savedUser);
    }

}
