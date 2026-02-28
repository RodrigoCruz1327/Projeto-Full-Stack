package com.seuprojeto.usuarios.dtos;

import com.seuprojeto.usuarios.models.ProdutoModel;

import java.util.UUID;

// DTO de resposta usado para retornar dados do produto ao cliente
public record ProdutoResponseDto(

        // Identificador único do produto
        UUID id,

        // Nome do produto
        String nome,

        // Valor do produto
        Double valor

) {

    // Método utilitário para converter a entidade (Model)
    // em DTO de resposta
    public static ProdutoResponseDto fromEntity(ProdutoModel produto) {

        // Cria um novo DTO usando os dados vindos da entidade
        return new ProdutoResponseDto(
                produto.getId(),
                produto.getNome(),
                produto.getValor()
        );
    }
}