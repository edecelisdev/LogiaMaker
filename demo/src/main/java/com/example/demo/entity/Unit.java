package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (
    name = "unit",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_unit_course_title",
            columnNames = {"course_id", "title"}
        ),
        @UniqueConstraint(
            name = "uk_unit_course_position",
            columnNames = {"course_id", "position"}
        )
    }
)
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class Unit {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 20)
    private String title;

    @Column (length = 255)
    private String description;

    @Column (precision = 2, nullable = false)
    private int position;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "course_id", nullable = false)
    Course course;
}
