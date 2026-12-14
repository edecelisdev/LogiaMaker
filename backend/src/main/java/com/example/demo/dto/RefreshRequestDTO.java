package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

// Se usa tanto en /auth/refresh como en /auth/logout
public record RefreshRequestDTO(
    @NotBlank
    String email,

    @NotBlank
    String refreshToken
) {}
