package com.example.userservice.dto.request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PendingSignUpRedisDto implements Serializable {

    private String name;
    private String email;
    private String phoneNo;
    private LocalDate dob;
    private String username;
    private String encodedPassword;
    private String otpHash;
    private int attempts;
}
