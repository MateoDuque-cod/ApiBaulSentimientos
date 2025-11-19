package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import lombok.Data;
import java.math.BigDecimal;


@Data
public class DetalleCompraRequestDto {

        private Integer productoId;
        private int cantidad = 0;
        private BigDecimal precioUnitario = BigDecimal.ZERO;
    
}