package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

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

    private List<CategoriaResponseDTO> categorias;

    private LocalDate fechaVencimiento;

    private LocalDateTime fechaCreacion;

    private LocalDateTime fechaModificacion;

    public static ProductoResponseDTO fromEntity(Producto p) {
        List<CategoriaResponseDTO> categorias = p.getProductoCategorias().stream()
                .map(pc -> CategoriaResponseDTO.fromEntity(pc.getCategoria()))
                .collect(Collectors.toList());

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
                .categorias(categorias)
                .build();
    }
}
