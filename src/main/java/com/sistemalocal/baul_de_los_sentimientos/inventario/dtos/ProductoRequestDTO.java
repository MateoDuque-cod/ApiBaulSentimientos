package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductoRequestDTO {

    @NotBlank
    private String nombre;

    private String descripcion;

    @NotNull
    private BigDecimal margen;

    @Min(0)
    private Integer stockMinimo;

    private LocalDate fechaVencimiento;

    private List<Integer> categoriaIds;

}
