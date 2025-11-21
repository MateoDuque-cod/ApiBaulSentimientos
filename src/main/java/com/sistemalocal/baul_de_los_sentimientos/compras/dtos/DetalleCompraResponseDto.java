package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.sistemalocal.baul_de_los_sentimientos.compras.entities.DetalleCompra;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetalleCompraResponseDto {

        private Integer id;

        private Integer productoId;

        private String productoNombre;

        private int cantidad;

        private BigDecimal precioUnitario;

        private BigDecimal subtotal;

        public static DetalleCompraResponseDto fromEntity(DetalleCompra dc) {

                return DetalleCompraResponseDto.builder()
                                .id(dc.getId())
                                .productoId(dc.getProducto().getId())
                                .productoNombre(dc.getProducto().getNombre())
                                .cantidad(dc.getCantidad())
                                .precioUnitario(dc.getPrecioUnitario())
                                .subtotal(dc.getSubtotal())
                                .build();
        }

}