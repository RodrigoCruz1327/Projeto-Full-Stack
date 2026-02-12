package com.seuprojeto.usuarios.controllers;

import com.seuprojeto.usuarios.dtos.AuthRequestDto;
import com.seuprojeto.usuarios.dtos.AuthResponseDto;
import com.seuprojeto.usuarios.dtos.RegisterUserDto;
import com.seuprojeto.usuarios.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto> register(@RequestBody @Valid RegisterUserDto dto) {
        AuthResponseDto response = authService.register(dto);
        return ResponseEntity.status(201).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody @Valid AuthRequestDto dto) {
        AuthResponseDto response = authService.login(dto);
        return ResponseEntity.ok(response);
    }
}
