package com.example.demo.entity;

import java.time.LocalDate;

import com.example.demo.model.enums.UserRole;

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
@Table (name = "app_user")
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 

public class User {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false, length = 20)
    private UserRole role;

    @Column (nullable = false, length = 100)
    private String name;

    @Column (nullable = false, unique = true, length = 150)
    private String email;

    @Column (nullable = false, length = 255)
    private String passwordHash;

    @Column (nullable = false, precision = 4)
    private int streak;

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

}
