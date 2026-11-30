package com.example.userservice.controller;

import com.example.userservice.dto.request.UpdateUserRequestDto;
import com.example.userservice.dto.response.UpdateUserResponseDto;
import com.example.userservice.dto.response.UserResponseDto;
import com.example.userservice.service.UserService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/srm/admin")
public class AdminController {

    private UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateUserResponseDto> updateUser(@Valid @RequestBody UpdateUserRequestDto request,
                                                            @PathVariable Long id){
        return ResponseEntity.ok(userService.updateUser(request, id));
    }

    @PatchMapping("/soft-delete/{id}")
    public ResponseEntity<Void> softDeleteuser(@PathVariable Long id){
        userService.softDelete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/mark-banned/{id}")
    public ResponseEntity<String> markUserBanned(@PathVariable Long id){
        return ResponseEntity.ok(userService.markUserBanned(id));
    }

    @PatchMapping("/mark-unbanned/{id}")
    public ResponseEntity<String> markUserUnbanned(@PathVariable Long id){
        return ResponseEntity.ok(userService.markUserUnbanned(id));
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
