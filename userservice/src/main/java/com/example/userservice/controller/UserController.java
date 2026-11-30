package com.example.userservice.controller;

import com.example.userservice.dto.request.AddressRequestDto;
import com.example.userservice.dto.request.UpdateUserRequestDto;
import com.example.userservice.dto.response.AddressResponseDto;
import com.example.userservice.dto.response.UpdateUserResponseDto;
import com.example.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/srm/user")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/new-address/{id}")
    public ResponseEntity<AddressResponseDto> addAddress(@Valid @RequestBody AddressRequestDto request, @PathVariable Long id) {
        return ResponseEntity.ok(userService.addAddress(request, id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateUserResponseDto> updateUser(@Valid @RequestBody UpdateUserRequestDto request,
                                                            @PathVariable Long id){
        return ResponseEntity.ok(userService.updateUser(request, id));
    }

    @PutMapping("/update-address/{id}")
    public ResponseEntity<AddressResponseDto> updateAddress(@Valid @RequestBody AddressRequestDto request, @PathVariable  Long id){
        return ResponseEntity.ok(userService.updateAddress(request, id));
    }

    @GetMapping("/address/{id}")
    public ResponseEntity<AddressResponseDto> getAddress(@Valid @PathVariable Long id){
        return ResponseEntity.ok(userService.getAddress(id));
    }

    @DeleteMapping("/address/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long id){
        userService.deleteAddress(id);
        return ResponseEntity.noContent().build();
    }
}
