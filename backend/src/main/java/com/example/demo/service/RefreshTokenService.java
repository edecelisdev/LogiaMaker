package com.example.demo.service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;


// Guarda en memoria el refresh token de cada usuario (email -> refreshToken).
@Service
public class RefreshTokenService {

    private final Map<String, String> refreshTokens = new HashMap<>();

    // Genera y almacena un refresh token para un usuario
    public String crearRefreshToken(String username) {
        String token = UUID.randomUUID().toString();
        refreshTokens.put(username, token);
        return token;
    }

    // Comprueba si el refresh token entregado sigue siendo valido
    public boolean esRefreshTokenValido(String username, String tokenRecibido) {
        String tokenGuardado = refreshTokens.get(username);
        return tokenGuardado != null && tokenGuardado.equals(tokenRecibido);
    }

    // Invalida el refresh token (logout)
    public void invalidar(String username) {
        refreshTokens.remove(username);
    }
}
