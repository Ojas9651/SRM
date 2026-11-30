package com.example.userservice.service;

import com.example.userservice.dto.request.AddressRequestDto;
import com.example.userservice.dto.request.UpdateUserRequestDto;
import com.example.userservice.dto.response.AddressResponseDto;
import com.example.userservice.dto.response.UpdateUserResponseDto;
import com.example.userservice.dto.response.UserResponseDto;
import com.example.userservice.entity.User;
import com.example.userservice.entity.UserAddress;
import com.example.userservice.repository.AddressRepository;
import com.example.userservice.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;
    private AddressRepository addressRepository;

    public UserService(UserRepository userRepository,
                       AddressRepository addressRepository) {
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
    }

    @Transactional
    public UpdateUserResponseDto updateUser(UpdateUserRequestDto request, Long id){

        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        if(user.isSoftDeleted()) throw new RuntimeException("User not found");

        if(user.isBanned()) throw new RuntimeException("User banned cannot update the account, please contact to admin");

        if(userRepository.existsByPhoneNoAndIdNot(request.getPhoneNo(), id)){
            throw new RuntimeException("Phone number already exists");
        }

        user.setName(request.getName());
        user.setPhoneNo(request.getPhoneNo());
        user.setDob(request.getDob());
        user.setUpdatedAt(LocalDateTime.now());
        return UpdateUserResponseDto.response(user);
    }

    @Transactional
    public void softDelete(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        if(user.isSoftDeleted()){
            throw new RuntimeException("User not found");
        }

        user.setSoftDeleted(true);
        user.setUpdatedAt(LocalDateTime.now());
    }

    @Transactional
    public String markUserBanned(Long id){

        User user  = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        if(user.isSoftDeleted()) throw new RuntimeException("User is soft deleted");

        user.setBanned(true);

        user.setUpdatedAt(LocalDateTime.now());

        return "User with id" + id + " is banned";
    }

    @Transactional
    public String markUserUnbanned(Long id){

        User user  = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        if(user.isSoftDeleted()) throw new RuntimeException("User is soft deleted");

        user.setBanned(false);

        user.setUpdatedAt(LocalDateTime.now());

        return "User with id" + id + " is now unbanned";
    }

    @Transactional
    public AddressResponseDto addAddress(AddressRequestDto request, Long id){

        UserAddress address = new UserAddress();

        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        address.setLabel(request.getLabel());
        address.setArea(request.getArea());
        address.setCity(request.getCity());
        address.setCountry(request.getCountry());
        address.setHouseInfo(request.getHouseInfo());
        address.setLandmark(request.getLandmark());
        address.setUser(user);
        address.setPincode(request.getPincode());
        address.setState(request.getState());
        address.setCreatedAt(LocalDateTime.now());
        address.setUpdatedAt(LocalDateTime.now());

        addressRepository.save(address);

        return AddressResponseDto.response(address);
    }

    @Transactional
    public AddressResponseDto updateAddress(AddressRequestDto request, Long id){

        UserAddress address = addressRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Address not found")
        );

        address.setLabel(request.getLabel());
        address.setArea(request.getArea());
        address.setCity(request.getCity());
        address.setCountry(request.getCountry());
        address.setHouseInfo(request.getHouseInfo());
        address.setLandmark(request.getLandmark());
        address.setUser(address.getUser());
        address.setPincode(request.getPincode());
        address.setState(request.getState());
        address.setUpdatedAt(LocalDateTime.now());

        return AddressResponseDto.response(address);
    }

    @Transactional
    public AddressResponseDto getAddress(Long id){

        UserAddress address = addressRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Address not found")
        );

        return AddressResponseDto.response(address);
    }

    @Transactional
    public AddressResponseDto deleteAddress(Long id){
        UserAddress address = addressRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Address not found")
        );

        addressRepository.delete(address);
        return AddressResponseDto.response(address);
    }

    @Transactional
    public List<UserResponseDto> getAllUsers(){
        List<User> users = userRepository.findAll();

        List<UserResponseDto> response = new ArrayList<>();

        for(User user : users){
            response.add(UserResponseDto.response(user));
        }

        return response;
    }
}
