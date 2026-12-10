package com.example.demo.dto.report;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Crear un reporte: el reporter sale del token y el estado inicial es PENDING
public record ReportRequestDTO(
    @NotBlank
    @Size(max = 255)
    String reason,

    @NotNull
    Long courseId
) {}
