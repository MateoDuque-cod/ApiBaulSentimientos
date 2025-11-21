package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoriaRequestDTO {

    @NotBlank(message = "El nombre de la categoria es obligatorio.")
    private String nombre;
    private Boolean activo;

}
