package com.seuprojeto.usuarios.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProdutoRecordDto(

        // Nome obrigatório e não pode ser vazio
        @NotBlank(message = "O nome é obrigatório")
        String nome,

        // Valor obrigatório e deve ser maior que zero
        @NotNull(message = "O valor é obrigatório")
        @Positive(message = "O valor deve ser maior que zero")
        Double valor

) {}