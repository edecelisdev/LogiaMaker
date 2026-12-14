package com.example.demo.entity;

import com.example.demo.model.enums.LessonType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name = "lessons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Lesson {
    private Long id;

    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    private LessonType type;

    private int position;

    private Unit unit;
}
