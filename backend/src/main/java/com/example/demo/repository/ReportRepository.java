package com.example.demo.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Report;
import com.example.demo.entity.User;

public interface ReportRepository extends JpaRepository<Report, Long> {

    // Filtro por estado (con orden)
    List<Report> findByStatus(String status, Sort sort);

    // Reportes resueltos por un usuario (se usa al borrar ese usuario)
    List<Report> findByResolverBy(User resolverBy);
}
