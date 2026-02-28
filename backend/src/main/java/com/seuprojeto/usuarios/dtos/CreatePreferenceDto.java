package com.seuprojeto.usuarios.dtos;

import lombok.Data;
import java.util.List;

// @Data do Lombok gera automaticamente:
// - Getters
// - Setters
// - toString()
// - equals()
// - hashCode()
@Data
public class CreatePreferenceDto {

    // Lista de itens que irão compor a preferência de pagamento
    // Cada item normalmente contém:
    // - título
    // - quantidade
    // - preço unitário
    private List<ItemDto> items;
}