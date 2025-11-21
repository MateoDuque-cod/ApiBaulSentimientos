package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;


import lombok.Data;


import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

@Data
public class CompraRequestDto {

    private Integer proveedorId;

    private String metodoPago;

    private String estado;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaCompra;

    private List<DetalleCompraRequestDto> detalles;

}
