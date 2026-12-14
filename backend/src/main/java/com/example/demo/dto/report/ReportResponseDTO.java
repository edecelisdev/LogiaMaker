package com.example.demo.dto.report;

import java.time.LocalDate;

public record ReportResponseDTO(
    Long id,
    String reason,
    String status,
    LocalDate createdAt,
    LocalDate resolvedAt,
    Long reporterId,
    Long resolverById,
    Long courseId
) {}
