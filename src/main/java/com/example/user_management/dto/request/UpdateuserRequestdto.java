package com.example.user_management.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class UpdateuserRequestdto {
    @Size(min=3)
    private String username;

    @Email
    private String email;
}
