package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import lombok.Data;
import java.util.List;

@Data
public class CompraRequestDto {

    private Integer usuarioId;

    private List<DetalleCompraRequestDto> detalles;
    
}