package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class CompraResponseDto {

    private Integer id;

    private LocalDateTime fechaCompra;

    private BigDecimal totalCompra;

    private String usuarioNombre;

    private List<DetalleCompraResponseDto> detalles;
    
}