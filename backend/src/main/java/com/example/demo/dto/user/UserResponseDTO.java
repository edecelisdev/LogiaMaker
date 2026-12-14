package com.example.demo.dto.user;

import java.time.LocalDate;

import com.example.demo.model.enums.UserRole;

// Respuesta de usuario: nunca incluye la contrasena ni el hash
public record UserResponseDTO(
    Long id,
    UserRole role,
    String name,
    String email,
    int streak,
    int level,
    LocalDate lastActivityDate,
    String photo,
    String banner,
    LocalDate createdAt,
    String status
) {}
