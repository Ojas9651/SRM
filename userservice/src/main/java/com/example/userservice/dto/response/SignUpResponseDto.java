package com.example.userservice.dto.response;

import com.example.userservice.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class SignUpResponseDto {

    private Long id;
    private String name;
    private String email;
    private String phoneNo;
    private LocalDate dob;
    private String username;

    public static SignUpResponseDto response(User user){
        return new SignUpResponseDto(user.getId(), user.getName(), user.getEmail(), user.getPhoneNo(),
                user.getDob(), user.getUsername());
    }
}
