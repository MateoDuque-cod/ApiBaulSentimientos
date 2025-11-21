package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Servicio;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ServicioResponseDTO {

    private Integer id;

    private int usuarioId;

    private String usuario;

    private String nombre;

    private BigDecimal precio;

    private Boolean activo;

    private LocalDateTime fechaCreacion;

    private LocalDateTime fechaModificacion;

    public static ServicioResponseDTO fromEntity(Servicio s){

        return ServicioResponseDTO.builder()
        .id(s.getId())
        .usuarioId(s.getUsuario().getId())
        .usuario(s.getUsuario().getNombre())
        .nombre(s.getNombre())
        .precio(s.getPrecio())
        .activo(s.getActivo())
        .fechaCreacion(s.getFechaCreacion())
        .fechaModificacion(s.getFechaModificacion())
        .build();   
    }

}
