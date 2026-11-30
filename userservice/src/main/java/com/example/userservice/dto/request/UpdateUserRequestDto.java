package com.example.userservice.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor

public class UpdateUserRequestDto {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Phone No is required")
    @Size(min = 10, max = 14)
    @Pattern(regexp = "^(\\+91)?[6-9][0-9]{9}$", message = "Invalid Indian mobile number")
    private String phoneNo;

    @Past(message = "DOB should be in past")
    private LocalDate dob;
}
