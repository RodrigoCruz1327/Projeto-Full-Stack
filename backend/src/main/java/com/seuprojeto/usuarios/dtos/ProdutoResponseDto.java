package com.seuprojeto.usuarios.dtos;

import com.seuprojeto.usuarios.models.ProdutoModel;

import java.util.UUID;

public record ProdutoResponseDto(
        UUID id,
        String nome,
        Double valor
) {

    public static ProdutoResponseDto fromEntity(ProdutoModel produto) {
        return new ProdutoResponseDto(
                produto.getId(),
                produto.getNome(),
                produto.getValor()
        );
    }
}
