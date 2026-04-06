package com.example.user_management.dto.response;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class AuthResponsedto {
    private String token;
    private String type="Bearer";
    private String username;
    private String email;
}
