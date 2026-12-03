package com.example.demo.entity;

import java.time.LocalDate;

import com.example.demo.model.enums.CourseStatus;
import com.example.demo.model.enums.CourseVisibility;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "course")
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class Course {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false, length = 10)
    private CourseVisibility visibility;

    @Enumerated (EnumType.STRING)
    private CourseStatus status;

    @Column (length = 7, nullable = false)
    private String themeColor;

    @Column (length = 50, nullable = false)
    private String icon;
    
    @Column (length = 50, nullable = false)
    private String coverImage;

    @Column (unique = true, nullable = false, length = 64)
    private String shareToken;

    private LocalDate createdAt;

    private LocalDate updatedAt;
}
