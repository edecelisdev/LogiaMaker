package com.example.demo.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.demo.model.enums.UserRole;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "app_user")
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 

public class User {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated (EnumType.STRING)
    @Column (nullable = false, length = 20)
    private UserRole role;

    @NotBlank
    @Size (min = 2, max = 100)
    @Column (nullable = false, length = 100)
    private String name;

    @NotBlank
    @Email
    @Column (nullable = false, unique = true, length = 150)
    private String email;

    @Column (nullable = false, length = 255)
    private String passwordHash;

    @Min (0)
    @Max (9999)
    @Column (nullable = false, precision = 4)
    private int streak;

    @Min (1)
    @Max (999)
    @Column (nullable = false, precision = 3)
    private int level;

    @Column (nullable = false)
    private LocalDate last_activity_date;

    private String photo;

    private String banner;

    @Column (nullable = false)
    private LocalDate createdAt;

    @Column (nullable = false, length = 10)
    private String status;

    // Uno a Muchos: un usuario crea muchos cursos (lado inverso, la FK esta en Course)
    @OneToMany (mappedBy = "creator", cascade = CascadeType.REMOVE)
    private List<Course> courses = new ArrayList<>();

    // Uno a Muchos: un usuario hace muchos reportes (lado inverso, la FK esta en Report)
    @OneToMany (mappedBy = "reporter", cascade = CascadeType.REMOVE)
    private List<Report> reports = new ArrayList<>();

}
