package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Producto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductoResponseDTO {

    private Integer id;

    private String nombre;

    private String descripcion;

    private BigDecimal margen;

    private BigDecimal precioVenta;

    private BigDecimal costoPromedio;

    private Boolean disponible;

    private int stockMinimo;

    private int stockDisponible;

    private LocalDate fechaVencimiento;

    private LocalDateTime fechaCreacion;

    private LocalDateTime fechaModificacion;


    public static ProductoResponseDTO fromEntity(Producto p) {

        return ProductoResponseDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .descripcion(p.getDescripcion())
                .margen(p.getMargen())
                .precioVenta(p.getPrecioVenta())
                .costoPromedio(p.getCostoPromedio())
                .disponible(p.getDisponible())
                .stockMinimo(p.getStockMinimo())
                .stockDisponible(p.getStockDisponible())
                .fechaVencimiento(p.getFechaVencimiento())
                .fechaCreacion(p.getFechaCreacion())
                .fechaModificacion(p.getFechaModificacion())
                .build();
    }
}
