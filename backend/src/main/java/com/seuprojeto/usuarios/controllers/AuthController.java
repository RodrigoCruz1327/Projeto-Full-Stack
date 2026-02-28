package com.seuprojeto.usuarios.controllers;

import com.seuprojeto.usuarios.dtos.AuthRequestDto;
import com.seuprojeto.usuarios.dtos.AuthResponseDto;
import com.seuprojeto.usuarios.dtos.RegisterUserDto;
import com.seuprojeto.usuarios.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Indica que a classe é um controller REST (retorna JSON automaticamente)
@RequestMapping("/api/v1/auth") // Define o caminho base para todos os endpoints
public class AuthController {

    // Service responsável pela regra de negócio (login e registro)
    private final AuthService authService;

    // Injeção de dependência via construtor
    // O Spring instancia o AuthService e injeta aqui automaticamente
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Endpoint responsável por registrar um novo usuário
    // URL final: POST /api/v1/auth/register
    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto> register(
            @RequestBody @Valid RegisterUserDto dto
    ) {

        // Chama o método do service que realiza o cadastro
        AuthResponseDto response = authService.register(dto);

        // Retorna HTTP 201 (Created) com os dados de autenticação no corpo
        return ResponseEntity.status(201).body(response);
    }

    // Endpoint responsável por autenticar um usuário
    // URL final: POST /api/v1/auth/login
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(
            @RequestBody @Valid AuthRequestDto dto
    ) {

        // Chama o service para validar credenciais e gerar token
        AuthResponseDto response = authService.login(dto);

        // Retorna HTTP 200 (OK) com os dados de autenticação
        return ResponseEntity.ok(response);
    }
}