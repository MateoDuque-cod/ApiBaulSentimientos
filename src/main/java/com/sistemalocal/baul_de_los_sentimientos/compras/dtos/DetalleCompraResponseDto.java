package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import lombok.Data;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class DetalleCompraResponseDto {

        @JsonProperty("producto_nombre")
        private String productoNombre;

        @JsonProperty("cantidad")
        private int cantidad;

        @JsonProperty("precio_unitario")
        private BigDecimal precioUnitario;

        @JsonProperty("subtotal")
        private BigDecimal subtotal;
    
}