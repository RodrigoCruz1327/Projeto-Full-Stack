package com.seuprojeto.usuarios.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProdutoRecordDto(
        @NotBlank String nome,
        @NotNull Double valor
) {}
