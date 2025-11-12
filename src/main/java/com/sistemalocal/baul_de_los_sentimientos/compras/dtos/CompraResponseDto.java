package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class CompraResponseDto {

    @JsonProperty("compra_id")
    private Integer compraId;

    @JsonProperty("proveedor_nombre")
    private String proveedorNombre;


    @JsonProperty("total_compra")
    private BigDecimal totalCompra = BigDecimal.ZERO;

    @JsonProperty("metodo_pago")
    private String metodoPago;

    private List<DetalleCompraResponseDto> detalles;

}