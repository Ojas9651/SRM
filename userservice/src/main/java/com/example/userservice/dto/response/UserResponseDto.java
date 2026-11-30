package com.example.userservice.dto.response;

import com.example.userservice.entity.Role;
import com.example.userservice.entity.User;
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

public class UserResponseDto {

        private Long id;
        private String name;
        private String email;
        private String phoneNo;
        private LocalDate dob;
        private String username;
        private boolean isSoftDeleted;
        private boolean isBanned;
        private Role role;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public static UserResponseDto response(User user){
            return new UserResponseDto(
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getPhoneNo(),
                    user.getDob(),
                    user.getUsername(),
                    user.isSoftDeleted(),
                    user.isBanned(),
                    user.getRole(),
                    user.getUpdatedAt(),
                    user.getUpdatedAt()
            );
    }

}
