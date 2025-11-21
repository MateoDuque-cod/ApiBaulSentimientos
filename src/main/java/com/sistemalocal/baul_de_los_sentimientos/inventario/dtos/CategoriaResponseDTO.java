package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import java.time.LocalDateTime;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Categoria;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class CategoriaResponseDTO {

    private Integer id;

    private String nombre;

    private Boolean activo;

    private LocalDateTime fechaCreacion;

    public static CategoriaResponseDTO fromEntity(Categoria c) {

        return CategoriaResponseDTO.builder()
                .id(c.getId())
                .nombre(c.getNombre())
                .activo(c.getActivo())
                .fechaCreacion(c.getFechaCreacion())
                .build();
    }

}
