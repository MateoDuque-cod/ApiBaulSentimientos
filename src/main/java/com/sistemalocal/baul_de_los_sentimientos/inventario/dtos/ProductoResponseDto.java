package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductoResponseDto {

    private Integer id;

    private Integer categoriaId;

    private String categoriaNombre;

    private String tipoProducto;

    private String nombre;

    private String descripcion;

    private BigDecimal precioVenta;

    private Boolean disponible;

    private int stockDisponible;

    private int stockMinimo;
    
}