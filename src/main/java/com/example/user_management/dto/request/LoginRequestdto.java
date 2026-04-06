package com.example.user_management.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class LoginRequestdto {
    @NotBlank(message = "entrer un nom c obligatoire")
    @Size(min=3,max=20)
    private String username;

    @NotBlank(message = "c necessaire d'avoir un email")
    @Email(message = "email invalide")
    private String email;

    @NotBlank
    @Size(min=6,message="au moins 6 caracteres")
    private String password;

}
