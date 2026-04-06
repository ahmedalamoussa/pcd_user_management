package com.example.user_management.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RegisterRequestdto {
    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String password;
}
