package com.example.userservice.exception;

import org.springframework.http.HttpStatus;

public class UserServiceException extends RuntimeException {

    private HttpStatus status;

    public UserServiceException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }
}
