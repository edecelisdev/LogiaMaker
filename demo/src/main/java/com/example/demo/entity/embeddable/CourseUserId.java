package com.example.demo.entity.embeddable;

import java.io.Serializable;

import jakarta.persistence.Embeddable;

@Embeddable
public record CourseUserId(
    Long userId,
    Long courseId
) implements Serializable {}
