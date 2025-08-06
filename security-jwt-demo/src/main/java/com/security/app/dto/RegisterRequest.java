package com.security.app.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
}