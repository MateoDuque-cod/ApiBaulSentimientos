package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import lombok.Data;
import java.math.BigDecimal;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.TipoProducto;

@Data
public class ProductoRequestDto {

    private Integer categoriaId;

    private TipoProducto tipoProducto;

    private String nombre;

    private String descripcion;

    private BigDecimal precioVenta;

    private Boolean disponible = true;
    
}