package com.example.demo.dto.course;

import java.time.LocalDate;

import com.example.demo.model.enums.CourseStatus;
import com.example.demo.model.enums.CourseVisibility;

public record CourseResponseDTO(
    Long id,
    String description,
    CourseVisibility visibility,
    CourseStatus status,
    String themeColor,
    String icon,
    String coverImage,
    String shareToken,
    LocalDate createdAt,
    LocalDate updatedAt,
    Long creatorId
) {}
