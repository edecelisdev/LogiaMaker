package com.example.demo.dto.report;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Actualizar un reporte (MOD/ADMIN): cambia el estado, por ejemplo RESOLVED
public record ReportUpdateDTO(
    @NotBlank
    @Size(max = 10)
    String status
) {}
