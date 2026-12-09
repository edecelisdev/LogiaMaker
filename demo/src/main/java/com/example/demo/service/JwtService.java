package com.example.demo.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

// Servicio encargado de la generacion y validacion de tokens JWT.

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiracion;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    // Genera un token JWT con el email (subject) y el rol del usuario.

    public String generarToken(String username, String rol) {
        long ahora = System.currentTimeMillis();

        return Jwts.builder()
                .subject(username)
                .claim("rol", rol)
                .issuedAt(new Date(ahora))
                .expiration(new Date(ahora + expiracion))
                .signWith(getKey())
                .compact();
    }

    // Valida un token y devuelve el usuario asociado, o null si no es valido.
    public String validarYObtenerUsuario(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();
        } catch (Exception e) {
            return null; // token invalido o expirado
        }
    }

    // Obtiene el rol del usuario desde el token.

    public String obtenerRol(String token) {
        try {
            return Jwts.parser()
            .verifyWith(getKey())
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .getSubject();
        } catch (Exception e) {
            return null;
        }
    }
}
