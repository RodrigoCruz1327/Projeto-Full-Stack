package com.seuprojeto.usuarios.models;

import jakarta.persistence.*;
import java.util.UUID;

// Marca a classe como entidade JPA (mapeada para tabela no banco)
@Entity

// Define o nome da tabela no banco de dados
@Table(name = "tb_produto")
public class ProdutoModel {

    // Define como chave primária
    @Id

    // Geração automática do UUID
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    // Nome do produto (coluna padrão)
    private String nome;

    // Valor do produto
    private Double valor;

    // Getter do ID
    public UUID getId() {
        return id;
    }

    // Setter do ID
    public void setId(UUID id) {
        this.id = id;
    }

    // Getter do nome
    public String getNome() {
        return nome;
    }

    // Setter do nome
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter do valor
    public Double getValor() {
        return valor;
    }

    // Setter do valor
    public void setValor(Double valor) {
        this.valor = valor;
    }
}