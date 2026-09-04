package com.cbcbourse.profilinvestisement.dto;

import com.cbcbourse.profilinvestisement.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AuthDto {

    public record RegisterRequest(
            @NotBlank String nom,
            @NotBlank @Email String email,
            @NotBlank String motDePasse,
            @NotNull Role role
    ) {}

    public record LoginRequest(
            @NotBlank @Email String email,
            @NotBlank String motDePasse
    ) {}

    public record AuthResponse(
            String token,
            String email,
            String nom,
            Role role
    ) {}
}
