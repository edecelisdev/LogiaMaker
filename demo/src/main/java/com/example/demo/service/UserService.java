package com.example.demo.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.user.RegisterRequestDTO;
import com.example.demo.dto.user.UserRequestDTO;
import com.example.demo.dto.user.UserResponseDTO;
import com.example.demo.entity.Report;
import com.example.demo.entity.User;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.NotFoundException;
import com.example.demo.model.enums.UserRole;
import com.example.demo.repository.ReportRepository;
import com.example.demo.repository.UserRepository;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final ReportRepository reportRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       ReportRepository reportRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.reportRepository = reportRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Metodos para la autenticacion

    public User buscarPorEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public boolean passwordCoincide(User user, String passwordPlano) {
        return passwordEncoder.matches(passwordPlano, user.getPasswordHash());
    }

    // Registro publico: el rol siempre es USER
    public UserResponseDTO register(RegisterRequestDTO dto) {
        return crear(dto.name(), dto.email(), dto.password(), UserRole.USER);
    }

    // CRUD
    public List<UserResponseDTO> findAll(String name) {
        Sort sort = Sort.by("name");
        List<User> users;
        if (name == null) {
            users = userRepository.findAll(sort);
        } else {
            users = userRepository.findByNameContaining(name, sort);
        }

        List<UserResponseDTO> resultado = new ArrayList<>();
        for (User u : users) {
            resultado.add(toDTO(u));
        }
        return resultado;
    }

    public UserResponseDTO findById(Long id) {
        return toDTO(buscar(id));
    }

    public UserResponseDTO create(UserRequestDTO dto) {
        return crear(dto.name(), dto.email(), dto.password(), convertirRol(dto.role()));
    }

    public UserResponseDTO update(Long id, UserRequestDTO dto) {
        User user = buscar(id);
        comprobarEmail(dto.email(), id);

        user.setRole(convertirRol(dto.role()));
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setPasswordHash(passwordEncoder.encode(dto.password()));
        return toDTO(userRepository.save(user));
    }

    public void delete(Long id) {
        User user = buscar(id);

        // Los reportes que este usuario resolvio se conservan, sin resolutor
        for (Report r : reportRepository.findByResolverBy(user)) {
            r.setResolverBy(null);
        }

        // Sus cursos y reportes se borran en cascada
        userRepository.delete(user);
    }

    // Metodos privados

    private UserResponseDTO crear(String name, String email, String password, UserRole role) {
        comprobarEmail(email, null);

        User user = new User();
        user.setRole(role);
        user.setName(name);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setStreak(0);
        user.setLevel(1);
        user.setLast_activity_date(LocalDate.now());
        user.setCreatedAt(LocalDate.now());
        user.setStatus("ACTIVE");
        return toDTO(userRepository.save(user));
    }

    private User buscar(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado: " + id));
    }

    // idActual es null al crear; al actualizar es el id del usuario que se edita
    private void comprobarEmail(String email, Long idActual) {
        Optional<User> existente = userRepository.findByEmail(email);
        if (existente.isPresent() && !existente.get().getId().equals(idActual)) {
            throw new BadRequestException("Ya existe un usuario con el email " + email);
        }
    }

    private UserRole convertirRol(String role) {
        try {
            return UserRole.valueOf(role.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Rol no válido: " + role + " (USER, MOD o ADMIN)");
        }
    }

    private UserResponseDTO toDTO(User u) {
        return new UserResponseDTO(
                u.getId(),
                u.getRole(),
                u.getName(),
                u.getEmail(),
                u.getStreak(),
                u.getLevel(),
                u.getLast_activity_date(),
                u.getPhoto(),
                u.getBanner(),
                u.getCreatedAt(),
                u.getStatus());
    }
}
