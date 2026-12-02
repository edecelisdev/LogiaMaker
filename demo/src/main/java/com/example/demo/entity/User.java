package com.example.demo.entity;

import java.time.LocalDate;

import com.example.demo.model.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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

    @Column (nullable = false, length = 20)
    private Role role;

    @Column (nullable = false, length = 100)
    private String name;

    @Column (nullable = false, unique = true, length = 150)
    private String email;

    @Column (nullable = false, length = 255)
    private String passwordHash;

    private int streak;

    private int level;

    private LocalDate last_activity_date;

    private String photo;

    private String banner;

    private String stripe_customer_id;

    private LocalDate created_at;

    private String status;

}
