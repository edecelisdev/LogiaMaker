package com.example.demo.dto;

public record UnitResponseDTO(
    Long id,
    String title,
    String description,
    int position,
    Long courseId
) {}
