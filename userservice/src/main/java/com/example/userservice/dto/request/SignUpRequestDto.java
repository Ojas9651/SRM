package com.example.userservice.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor

public class SignUpRequestDto {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email
    private String email;

    @NotBlank(message = "Phone No is required")
    @Size(min = 10, max = 14)
    @Pattern(regexp = "^(\\+91)?[6-9][0-9]{9}$", message = "Invalid Indian mobile number")
    private String phoneNo;

    @NotNull(message = "DOB is required")
    @Past(message = "DOB should be in Past")
    private LocalDate dob;

    @NotBlank(message = "Username is required")
    @Size(min = 5, max = 50)
    private String username;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 200)
    private String password;

}
