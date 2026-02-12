package com.seuprojeto.usuarios.dtos;

public record AuthResponseDto(
        String token,
        String nome,
        String email,
        String role
) {}
