package com.seuprojeto.usuarios.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// DTO utilizado para receber dados no cadastro de usuário
public record RegisterUserDto(

        // Nome obrigatório e não pode ser vazio
        @NotBlank(message = "O nome é obrigatório")
        String nome,

        // Deve ser um e-mail válido e não pode ser vazio
        @Email(message = "E-mail inválido")
        @NotBlank(message = "O e-mail é obrigatório")
        String email,

        // Senha obrigatória com tamanho mínimo de 6 caracteres
        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 6, message = "A senha deve ter no mínimo 6 caracteres")
        String senha

) {}