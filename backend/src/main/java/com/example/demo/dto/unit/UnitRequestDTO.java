package com.example.demo.dto.unit;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UnitRequestDTO(
    @NotBlank
    @Size(max = 20)
    String title,

    @Size(max = 255)
    String description,

    @Min(1)
    @Max(99)
    int position,

    @NotNull
    Long courseId
) {}
