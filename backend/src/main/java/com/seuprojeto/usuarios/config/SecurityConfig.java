package com.seuprojeto.usuarios.config;

import com.seuprojeto.usuarios.security.JwtAuthenticationFilter;
import com.seuprojeto.usuarios.security.JwtUtil;
import com.seuprojeto.usuarios.services.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

// Classe principal de configuração de segurança
@Configuration
@EnableMethodSecurity(prePostEnabled = true) // Permite uso de @PreAuthorize nos métodos
public class SecurityConfig {

    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService customUserDetailsService;

    // Injeção de dependências necessárias para autenticação
    public SecurityConfig(JwtUtil jwtUtil, CustomUserDetailsService customUserDetailsService) {
        this.jwtUtil = jwtUtil;
        this.customUserDetailsService = customUserDetailsService;
    }

    // Configuração principal do Spring Security
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        // Cria o filtro responsável por validar o JWT em cada requisição
        JwtAuthenticationFilter jwtFilter = new JwtAuthenticationFilter(jwtUtil);

        http
            // Desativa CSRF (comum em APIs stateless com JWT)
            .csrf(csrf -> csrf.disable())

            // Ativa CORS usando configuração definida abaixo
            .cors(cors -> {})

            // Define que a aplicação não usará sessão (stateless)
            .sessionManagement(sm ->
                sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            // Define regras de autorização
            .authorizeHttpRequests(auth -> auth

                // Rotas públicas (não precisam de autenticação)
                .requestMatchers(
                    "/api/v1/auth/**",       // login e registro
                    "/api/v1/produtos/**",   // produtos liberados
                    "/pagamentos/**",        // integração Mercado Pago
                    "/h2-console/**",        // console do banco H2
                    "/v3/api-docs/**",       // documentação OpenAPI
                    "/swagger-ui/**"         // Swagger UI
                ).permitAll()

                // Qualquer outra rota precisa estar autenticada
                .anyRequest().authenticated()
            )

            // Adiciona o filtro JWT antes do filtro padrão de autenticação
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        // Permite que o H2 Console funcione (desativa proteção de frame)
        http.headers(headers ->
            headers.frameOptions(frame -> frame.disable())
        );

        return http.build();
    }

    // Configuração de CORS usada pelo Spring Security
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();

        // Permite envio de cookies e headers de autenticação
        config.setAllowCredentials(true);

        // Origens permitidas
        config.addAllowedOrigin("http://localhost:5173"); // frontend local
        config.addAllowedOrigin("https://seu-dominio.com"); // produção

        // Permite qualquer header
        config.addAllowedHeader("*");

        // Permite qualquer método (GET, POST, etc)
        config.addAllowedMethod("*");

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        // Aplica configuração para todas as rotas
        source.registerCorsConfiguration("/**", config);

        return source;
    }

    // Bean para criptografar senhas com BCrypt
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}