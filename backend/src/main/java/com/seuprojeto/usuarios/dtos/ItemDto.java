package com.seuprojeto.usuarios.dtos;

import lombok.Data;

@Data
public class ItemDto {
    private String title;
    private int quantity;
    private double unit_price;
}
