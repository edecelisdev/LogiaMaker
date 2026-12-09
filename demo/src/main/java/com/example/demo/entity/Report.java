package com.example.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity 
@Table (name = "reports")
@Getter 
@Setter 
@NoArgsConstructor
@AllArgsConstructor 
public class Report {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    @Size (max = 255)
    @Column (length = 255)
    private String reason;

    private String status;
    
    private LocalDate createdAt;

    private LocalDate resolvedAt;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "user_id", nullable = false)
    private User reporter;
    
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "resolved_by")
    private User resolverBy;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "course_id", nullable = false)
    private Course course;
}
