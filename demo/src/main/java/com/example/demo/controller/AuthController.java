package com.example.demo.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.RefreshRequestDTO;
import com.example.demo.dto.user.RegisterRequestDTO;
import com.example.demo.dto.user.UserResponseDTO;
import com.example.demo.entity.User;
import com.example.demo.service.JwtService;
import com.example.demo.service.RefreshTokenService;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final UserService userService;

    public AuthController(JwtService jwtService,
                          RefreshTokenService refreshTokenService,
                          UserService userService) {
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody RegisterRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO req) {

        // 1. Validar credenciales contra la base de datos
        User user = userService.buscarPorEmail(req.email());
        if (user == null || !userService.passwordCoincide(user, req.password())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Credenciales inválidas"));
        }

        // 2. Access token (corto) y refresh token (largo)
        String accessToken = jwtService.generarToken(user.getEmail(), user.getRole().name());
        String refreshToken = refreshTokenService.crearRefreshToken(user.getEmail());

        return ResponseEntity.ok(Map.of(
                "access_token", accessToken,
                "token_type", "Bearer",
                "refresh_token", refreshToken
        ));
    }

    // Renovar: con un refresh token valido se emite un nuevo access token
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@Valid @RequestBody RefreshRequestDTO req) {

        if (!refreshTokenService.esRefreshTokenValido(req.email(), req.refreshToken())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Refresh token no válido"));
        }

        User user = userService.buscarPorEmail(req.email());
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Usuario no encontrado"));
        }

        String nuevoAccessToken = jwtService.generarToken(user.getEmail(), user.getRole().name());

        return ResponseEntity.ok(Map.of(
                "access_token", nuevoAccessToken,
                "token_type", "Bearer"
        ));
    }

    // Eliminar: se invalida el refresh token y ya no se pueden pedir mas access tokens
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@Valid @RequestBody RefreshRequestDTO req) {

        if (!refreshTokenService.esRefreshTokenValido(req.email(), req.refreshToken())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Refresh token no válido"));
        }

        refreshTokenService.invalidar(req.email());

        return ResponseEntity.ok(Map.of("mensaje", "Sesión cerrada correctamente"));
    }
}
