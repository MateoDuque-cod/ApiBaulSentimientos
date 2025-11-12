package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import lombok.Data;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class DetalleCompraRequestDto {

        @JsonProperty("producto_id")
        private Integer productoId;

        @JsonProperty("cantidad")
        private int cantidad = 0;
        
        @JsonProperty("precio_unitario")
        private BigDecimal precioUnitario = BigDecimal.ZERO;
    
}