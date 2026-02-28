package com.seuprojeto.usuarios.dtos;

// DTO de resposta enviado após login ou registro
// Também é um record (imutável e enxuto)
public record AuthResponseDto(

        // Token de autenticação (normalmente JWT)
        String token,

        // Nome do usuário autenticado
        String nome,

        // Email do usuário autenticado
        String email,

        // Papel/perfil do usuário (ex: ADMIN, USER)
        String role

) {}