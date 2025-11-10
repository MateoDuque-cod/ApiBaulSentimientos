package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class DetalleCompraResponseDto {

    private Integer productoId;

    private String productoNombre;

    private int cantidad;

    private BigDecimal precioUnitario;
    
    public BigDecimal getSubtotal() {
        return precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }
}