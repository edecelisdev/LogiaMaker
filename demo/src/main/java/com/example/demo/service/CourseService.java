package com.example.demo.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.course.CourseRequestDTO;
import com.example.demo.dto.course.CourseResponseDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.User;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.NotFoundException;
import com.example.demo.model.enums.CourseStatus;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.UserRepository;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public CourseService(CourseRepository courseRepository, UserRepository userRepository) {
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    public List<CourseResponseDTO> findAll(String status) {
        Sort sort = Sort.by("id");
        List<Course> courses;
        if (status == null) {
            courses = courseRepository.findAll(sort);
        } else {
            courses = courseRepository.findByStatus(convertirEstado(status), sort);
        }

        List<CourseResponseDTO> resultado = new ArrayList<>();
        for (Course c : courses) {
            resultado.add(toDTO(c));
        }
        return resultado;
    }

    public CourseResponseDTO findById(Long id) {
        return toDTO(buscar(id));
    }

    // El creador es el usuario del token (emailCreador)
    public CourseResponseDTO create(CourseRequestDTO dto, String emailCreador) {
        User creator = userRepository.findByEmail(emailCreador)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado: " + emailCreador));

        Course course = new Course();
        course.setDescription(dto.description());
        course.setVisibility(dto.visibility());
        course.setStatus(dto.status());
        course.setThemeColor(dto.themeColor());
        course.setIcon(dto.icon());
        course.setCoverImage(dto.coverImage());
        course.setShareToken(UUID.randomUUID().toString());
        course.setCreatedAt(LocalDate.now());
        course.setUpdatedAt(LocalDate.now());
        course.setCreator(creator);
        return toDTO(courseRepository.save(course));
    }

    public CourseResponseDTO update(Long id, CourseRequestDTO dto) {
        Course course = buscar(id);
        course.setDescription(dto.description());
        course.setVisibility(dto.visibility());
        course.setStatus(dto.status());
        course.setThemeColor(dto.themeColor());
        course.setIcon(dto.icon());
        course.setCoverImage(dto.coverImage());
        course.setUpdatedAt(LocalDate.now());
        return toDTO(courseRepository.save(course));
    }

    public void delete(Long id) {
        // Sus unidades y reportes se borran en cascada
        courseRepository.delete(buscar(id));
    }

    private Course buscar(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Curso no encontrado: " + id));
    }

    private CourseStatus convertirEstado(String status) {
        try {
            return CourseStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Estado no válido: " + status + " (DRAFT, PUBLISHED o HIDDEN)");
        }
    }

    private CourseResponseDTO toDTO(Course c) {
        return new CourseResponseDTO(
                c.getId(),
                c.getDescription(),
                c.getVisibility(),
                c.getStatus(),
                c.getThemeColor(),
                c.getIcon(),
                c.getCoverImage(),
                c.getShareToken(),
                c.getCreatedAt(),
                c.getUpdatedAt(),
                c.getCreator().getId());
    }
}
