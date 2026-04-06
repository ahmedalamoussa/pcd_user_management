package com.example.user_management.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponsedto {
    private Long id;
    private String username;
    private String email;
    private Set<String> roles;
    private boolean enabled;
}
