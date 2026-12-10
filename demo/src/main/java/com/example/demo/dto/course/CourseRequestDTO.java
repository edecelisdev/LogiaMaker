package com.example.demo.dto.course;

import com.example.demo.model.enums.CourseStatus;
import com.example.demo.model.enums.CourseVisibility;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CourseRequestDTO(
    @Size(max = 255)
    String description,

    @NotNull
    CourseVisibility visibility,

    @NotNull
    CourseStatus status,

    @NotBlank
    @Size(max = 7)
    String themeColor,

    @NotBlank
    @Size(max = 50)
    String icon,

    @NotBlank
    @Size(max = 50)
    String coverImage
) {}
