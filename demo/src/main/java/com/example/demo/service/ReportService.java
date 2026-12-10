package com.example.demo.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.report.ReportRequestDTO;
import com.example.demo.dto.report.ReportResponseDTO;
import com.example.demo.dto.report.ReportUpdateDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Report;
import com.example.demo.entity.User;
import com.example.demo.exception.NotFoundException;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.ReportRepository;
import com.example.demo.repository.UserRepository;

@Service
@Transactional
public class ReportService {

    private final ReportRepository reportRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public ReportService(ReportRepository reportRepository,
                         CourseRepository courseRepository,
                         UserRepository userRepository) {
        this.reportRepository = reportRepository;
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    public List<ReportResponseDTO> findAll(String status) {
        Sort sort = Sort.by("id");
        List<Report> reports;
        if (status == null) {
            reports = reportRepository.findAll(sort);
        } else {
            reports = reportRepository.findByStatus(status.toUpperCase(), sort);
        }

        List<ReportResponseDTO> resultado = new ArrayList<>();
        for (Report r : reports) {
            resultado.add(toDTO(r));
        }
        return resultado;
    }

    public ReportResponseDTO findById(Long id) {
        return toDTO(buscar(id));
    }

    // El reporter es el usuario del token y el estado inicial es PENDING
    public ReportResponseDTO create(ReportRequestDTO dto, String emailReporter) {
        Course course = courseRepository.findById(dto.courseId())
                .orElseThrow(() -> new NotFoundException("Curso no encontrado: " + dto.courseId()));

        Report report = new Report();
        report.setReason(dto.reason());
        report.setStatus("PENDING");
        report.setCreatedAt(LocalDate.now());
        report.setReporter(buscarUsuario(emailReporter));
        report.setCourse(course);
        return toDTO(reportRepository.save(report));
    }

    // Un MOD/ADMIN cambia el estado; queda registrado quien y cuando
    public ReportResponseDTO update(Long id, ReportUpdateDTO dto, String emailResolutor) {
        Report report = buscar(id);
        report.setStatus(dto.status().toUpperCase());
        report.setResolvedAt(LocalDate.now());
        report.setResolverBy(buscarUsuario(emailResolutor));
        return toDTO(reportRepository.save(report));
    }

    public void delete(Long id) {
        reportRepository.delete(buscar(id));
    }

    private Report buscar(Long id) {
        return reportRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reporte no encontrado: " + id));
    }

    private User buscarUsuario(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado: " + email));
    }

    private ReportResponseDTO toDTO(Report r) {
        Long resolverId = null;
        if (r.getResolverBy() != null) {
            resolverId = r.getResolverBy().getId();
        }
        return new ReportResponseDTO(
                r.getId(),
                r.getReason(),
                r.getStatus(),
                r.getCreatedAt(),
                r.getResolvedAt(),
                r.getReporter().getId(),
                resolverId,
                r.getCourse().getId());
    }
}
