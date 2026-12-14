package com.example.demo.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.demo.model.enums.CourseStatus;
import com.example.demo.model.enums.CourseVisibility;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "courses")
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class Course {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    @NotNull
    @Enumerated (EnumType.STRING)
    @Column (nullable = false, length = 10)
    private CourseVisibility visibility;

    @Enumerated (EnumType.STRING)
    @Column (length = 10)
    private CourseStatus status;

    @NotBlank
    @Size (max = 7)
    @Column (length = 7, nullable = false)
    private String themeColor;

    @NotBlank
    @Size (max = 50)
    @Column (length = 50, nullable = false)
    private String icon;
    
    @NotBlank
    @Size (max = 50)
    @Column (length = 50, nullable = false)
    private String coverImage;

    @Column (unique = true, nullable = false, length = 64)
    private String shareToken;

    @Column (nullable = false)
    private LocalDate createdAt;

    @Column (nullable = false)
    private LocalDate updatedAt;

    // Muchos a Uno: muchos cursos pertenecen a un creador (lado propietario, tiene la FK)
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "creator_id", nullable = false)
    private User creator;

    // Uno a Muchos: un curso tiene muchas unidades (si se borra el curso se borran sus unidades)
    @OneToMany (mappedBy = "courses", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Unit> units = new ArrayList<>();

    // Uno a Muchos: un curso recibe muchos reportes (si se borra el curso se borran sus reportes)
    @OneToMany (mappedBy = "courses", cascade = CascadeType.REMOVE)
    private List<Report> reports = new ArrayList<>();
}
