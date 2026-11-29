package com.example.userservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(unique = true, nullable = false, length = 150)
    private String email;

    @Column(unique = true, nullable = false, length = 15)
    private String phoneNo;

    private LocalDate dob;

    @Column(unique = true, nullable = false, length = 50)
    private String username;

    @Column(nullable = false, length = 250)
    private String password;

    @Column(nullable = false)
    private boolean isSoftDeleted;

    @Column(nullable = false)
    private boolean isBanned;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public User(
            String name, String email, String phoneNo, LocalDate dob, String username,
            String password, boolean isSoftDeleted, boolean isBanned, Role role
    ){
        this.name = name;
        this.email = email;
        this.phoneNo = phoneNo;
        this.dob = dob;
        this.username = username;
        this.password = password;
        this.isSoftDeleted = isSoftDeleted;
        this.isBanned = isBanned;
        this.role = role;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}
