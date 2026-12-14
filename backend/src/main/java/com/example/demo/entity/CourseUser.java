package com.example.demo.entity;

import java.time.LocalDate;

import com.example.demo.entity.embeddable.CourseUserId;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name = "courses_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseUser {

    @EmbeddedId
    private CourseUserId id = new CourseUserId();

    @ManyToOne (fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne (fetch = FetchType.LAZY)
    @MapsId("courseId")
    @JoinColumn(name = "course_id")
    private Course course;

    private LocalDate startedAt;
    
    private LocalDate completedAt;

    private int rating;
}
