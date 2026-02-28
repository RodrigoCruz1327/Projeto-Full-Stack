package com.seuprojeto.usuarios.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// Record é uma forma imutável e simplificada de criar classes DTO no Java.
// Ele automaticamente gera:
// - Construtor
// - Getters
// - equals()
// - hashCode()
// - toString()
public record AuthRequestDto(

        // Valida se o campo tem formato de e-mail válido
        @Email(message = "E-mail inválido")

        // Garante que não seja null nem vazio
        @NotBlank(message = "O e-mail é obrigatório")
        String email,

        // Garante que a senha não seja null nem vazia
        @NotBlank(message = "A senha é obrigatória")
        String senha

) {}