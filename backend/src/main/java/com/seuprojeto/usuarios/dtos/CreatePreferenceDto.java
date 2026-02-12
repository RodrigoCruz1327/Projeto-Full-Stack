package com.seuprojeto.usuarios.dtos;

import lombok.Data;
import java.util.List;

@Data
public class CreatePreferenceDto {
    private List<ItemDto> items;
}
