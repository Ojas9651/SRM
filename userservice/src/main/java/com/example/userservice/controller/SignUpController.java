package com.example.userservice.controller;

import com.example.userservice.dto.request.SignUpRequestDto;
import com.example.userservice.dto.request.VerifyOtpRequestDto;
import com.example.userservice.dto.response.SignUpResponseDto;
import com.example.userservice.service.SignUpService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/srm/signup")
public class SignUpController {

    private SignUpService signUpService;

    public SignUpController(SignUpService signUpService) {
        this.signUpService = signUpService;
    }

    @PostMapping
    public ResponseEntity<String> signUp(@Valid @RequestBody SignUpRequestDto request){
        return ResponseEntity.ok(signUpService.signUp(request));
    }

    @PostMapping("/verify")
    public ResponseEntity<SignUpResponseDto> verifyOtp(@Valid @RequestBody VerifyOtpRequestDto request){
        return ResponseEntity.status(HttpStatus.CREATED).body(signUpService.verifyOtpAndCreateUser(request));
    }
}
