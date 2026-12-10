package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.unit.UnitRequestDTO;
import com.example.demo.dto.unit.UnitResponseDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Unit;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.NotFoundException;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.UnitRepository;

@Service
@Transactional
public class UnitService {

    private final UnitRepository unitRepository;
    private final CourseRepository courseRepository;

    public UnitService(UnitRepository unitRepository, CourseRepository courseRepository) {
        this.unitRepository = unitRepository;
        this.courseRepository = courseRepository;
    }

    // Si se indica courseId, solo las unidades de ese curso ordenadas por posicion
    public List<UnitResponseDTO> findAll(Long courseId) {
        List<Unit> units;
        if (courseId == null) {
            units = unitRepository.findAll(Sort.by("id"));
        } else {
            units = unitRepository.findByCourseId(courseId, Sort.by("position"));
        }

        List<UnitResponseDTO> resultado = new ArrayList<>();
        for (Unit u : units) {
            resultado.add(toDTO(u));
        }
        return resultado;
    }

    public UnitResponseDTO findById(Long id) {
        return toDTO(buscar(id));
    }

    public UnitResponseDTO create(UnitRequestDTO dto) {
        Course course = buscarCurso(dto.courseId());
        comprobarDuplicados(dto, null);

        Unit unit = new Unit();
        unit.setTitle(dto.title());
        unit.setDescription(dto.description());
        unit.setPosition(dto.position());
        unit.setCourse(course);
        return toDTO(unitRepository.save(unit));
    }

    public UnitResponseDTO update(Long id, UnitRequestDTO dto) {
        Unit unit = buscar(id);
        Course course = buscarCurso(dto.courseId());
        comprobarDuplicados(dto, id);

        unit.setTitle(dto.title());
        unit.setDescription(dto.description());
        unit.setPosition(dto.position());
        unit.setCourse(course);
        return toDTO(unitRepository.save(unit));
    }

    public void delete(Long id) {
        unitRepository.delete(buscar(id));
    }

    private Unit buscar(Long id) {
        return unitRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Unidad no encontrada: " + id));
    }

    private Course buscarCurso(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Curso no encontrado: " + courseId));
    }

    // En un mismo curso no se puede repetir ni el titulo ni la posicion
    // idActual es null al crear; al actualizar es el id de la unidad que se edita
    private void comprobarDuplicados(UnitRequestDTO dto, Long idActual) {
        Optional<Unit> mismoTitulo = unitRepository.findByCourseIdAndTitle(dto.courseId(), dto.title());
        if (mismoTitulo.isPresent() && !mismoTitulo.get().getId().equals(idActual)) {
            throw new BadRequestException("Ya existe una unidad con ese título en el curso");
        }

        Optional<Unit> mismaPosicion = unitRepository.findByCourseIdAndPosition(dto.courseId(), dto.position());
        if (mismaPosicion.isPresent() && !mismaPosicion.get().getId().equals(idActual)) {
            throw new BadRequestException("Ya existe una unidad en esa posición del curso");
        }
    }

    private UnitResponseDTO toDTO(Unit u) {
        return new UnitResponseDTO(
                u.getId(),
                u.getTitle(),
                u.getDescription(),
                u.getPosition(),
                u.getCourse().getId());
    }
}
