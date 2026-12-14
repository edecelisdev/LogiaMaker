package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.report.ReportRequestDTO;
import com.example.demo.dto.report.ReportResponseDTO;
import com.example.demo.dto.report.ReportUpdateDTO;
import com.example.demo.service.ReportService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // GET /reports  o  GET /reports?status=PENDING
    @GetMapping
    public ResponseEntity<List<ReportResponseDTO>> findAll(@RequestParam(required = false) String status) {
        return ResponseEntity.ok(reportService.findAll(status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReportResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(reportService.findById(id));
    }

    // Cualquier usuario autenticado puede reportar un curso
    @PostMapping
    public ResponseEntity<ReportResponseDTO> create(@Valid @RequestBody ReportRequestDTO dto,
                                                    Authentication auth) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reportService.create(dto, auth.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReportResponseDTO> update(@PathVariable Long id,
                                                    @Valid @RequestBody ReportUpdateDTO dto,
                                                    Authentication auth) {
        return ResponseEntity.ok(reportService.update(id, dto, auth.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reportService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
