package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;

/**
 * Configuracion central de Spring Security.
 * - Rutas publicas: /auth/**
 * - El resto exige JWT y, segun la ruta, un rol concreto.
 * - Modo stateless (sin sesion de servidor).
 */
@Configuration
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt: las contrasenas nunca se guardan en claro
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**").permitAll()
                .requestMatchers("/error").permitAll()

                // Usuarios: solo ADMIN
                .requestMatchers("/users/**").hasRole("ADMIN")

                // Cursos y unidades: leer cualquier usuario autenticado, modificar MOD o ADMIN
                .requestMatchers(HttpMethod.GET, "/courses/**", "/units/**").authenticated()
                .requestMatchers("/courses/**", "/units/**").hasAnyRole("MOD", "ADMIN")

                // Reportes: crear cualquier usuario autenticado, el resto MOD o ADMIN
                .requestMatchers(HttpMethod.POST, "/reports").authenticated()
                .requestMatchers("/reports/**").hasAnyRole("MOD", "ADMIN")

                .anyRequest().denyAll()
            )

            // Respuestas JSON para 401 (sin token) y 403 (sin permisos)
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((request, response, e) -> {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\":\"No autenticado\"}");
                })
                .accessDeniedHandler((request, response, e) -> {
                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\":\"Acceso denegado\"}");
                })
            )

            // Nuestro filtro JWT antes del filtro estandar de usuario/contrasena
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
