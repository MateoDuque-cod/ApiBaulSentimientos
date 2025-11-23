package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class EntradaInventarioRequestDTO {

    
    private Integer productoId;

    private Integer cantidad;

    private BigDecimal costoUnitario;

    private String motivo;

    private Integer detalleCompraId;

}
