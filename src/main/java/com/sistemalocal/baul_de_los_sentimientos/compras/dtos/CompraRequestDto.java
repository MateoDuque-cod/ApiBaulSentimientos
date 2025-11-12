package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;


import lombok.Data;


import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class CompraRequestDto {

    @JsonProperty("proveedor_id")
    private Integer proveedorId;

    @JsonProperty("metodo_pago")
    private String metodoPago;

    @JsonProperty("fecha_compra")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaCompra;

    private List<DetalleCompraRequestDto> detalles;



}
