package com.example.userservice.dto.response;

import com.example.userservice.entity.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UpdateUserResponseDto {

    private String name;
    private String phoneNo;
    private LocalDate dob;
    private LocalDateTime updatedAt;

    public static UpdateUserResponseDto response(User user){
        return new UpdateUserResponseDto(user.getName(), user.getPhoneNo(), user.getDob(),
                user.getUpdatedAt());
    }
}
