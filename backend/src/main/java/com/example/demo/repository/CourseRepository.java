package com.example.demo.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Course;
import com.example.demo.model.enums.CourseStatus;

public interface CourseRepository extends JpaRepository<Course, Long> {

    // Filtro por estado (con orden)
    List<Course> findByStatus(CourseStatus status, Sort sort);
}
