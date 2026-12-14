package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.unit.UnitRequestDTO;
import com.example.demo.dto.unit.UnitResponseDTO;
import com.example.demo.service.UnitService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/units")
public class UnitController {

    private final UnitService unitService;

    public UnitController(UnitService unitService) {
        this.unitService = unitService;
    }

    // GET /units  o  GET /units?courseId=1
    @GetMapping
    public ResponseEntity<List<UnitResponseDTO>> findAll(@RequestParam(required = false) Long courseId) {
        return ResponseEntity.ok(unitService.findAll(courseId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UnitResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(unitService.findById(id));
    }

    @PostMapping
    public ResponseEntity<UnitResponseDTO> create(@Valid @RequestBody UnitRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(unitService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UnitResponseDTO> update(@PathVariable Long id,
                                                  @Valid @RequestBody UnitRequestDTO dto) {
        return ResponseEntity.ok(unitService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        unitService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
