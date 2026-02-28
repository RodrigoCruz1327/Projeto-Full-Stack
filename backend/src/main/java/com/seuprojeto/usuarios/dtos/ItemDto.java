package com.seuprojeto.usuarios.dtos;

import lombok.Data;

// @Data gera automaticamente:
// - Getters
// - Setters
// - toString()
// - equals()
// - hashCode()
@Data
public class ItemDto {

    // Título do produto que será exibido no checkout
    private String title;

    // Quantidade do item
    // Usando int porque não faz sentido quantidade fracionada
    private int quantity;

    // Preço unitário do item
    // double representa valores decimais (ex: 99.90)
    private double unit_price;
}