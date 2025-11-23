package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.DetalleCompraResponseDto;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.EntradaInventario;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EntradaInventarioResponseDTO {

    private Integer entradaId;
    private int usuarioId;
    private String usuario;
    private Integer productoId;
    private String producto;
    private BigDecimal costoUnitario;
    private Integer cantidad;
    private String motivo;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime fechaIngreso;

    private DetalleCompraResponseDto detalleCompra;



    public static EntradaInventarioResponseDTO fromEntity(EntradaInventario e) {

        return EntradaInventarioResponseDTO.builder()
                .entradaId(e.getEntradaId())
                .usuarioId(e.getUsuario().getId())
                .usuario(e.getUsuario().getNombre())
                .productoId(e.getProducto().getId())
                .producto(e.getProducto().getNombre())
                .costoUnitario(e.getCostoUnitario())
                .cantidad(e.getCantidad())
                .motivo(e.getMotivo())
                .fechaIngreso(e.getFechaIngreso())
                .detalleCompra(
                        Optional.ofNullable(e.getDetalleCompra())
                                .map(DetalleCompraResponseDto::fromEntity)
                                .orElse(null))
                .build();
    }
}
