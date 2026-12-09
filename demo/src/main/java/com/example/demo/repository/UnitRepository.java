package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Unit;

public interface UnitRepository extends JpaRepository<Unit, Long> {

    // Consulta sobre la relacion: unidades de un curso
    List<Unit> findByCourseId(Long courseId, Sort sort);

    // Para comprobar las restricciones unicas (curso+titulo y curso+posicion)
    Optional<Unit> findByCourseIdAndTitle(Long courseId, String title);

    Optional<Unit> findByCourseIdAndPosition(Long courseId, int position);
}
