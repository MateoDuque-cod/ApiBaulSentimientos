package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ServicioRequestDTO {

    @NotBlank(message = "El nombre del servicio es obligatorio.")
    private String nombre;

    @NotNull(message = "El precio es obligatorio.")
    private BigDecimal precio;

    private Boolean activo;

}
