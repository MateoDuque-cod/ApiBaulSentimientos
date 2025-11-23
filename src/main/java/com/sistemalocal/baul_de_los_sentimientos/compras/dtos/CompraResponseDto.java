package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Compra;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompraResponseDTO {

    private Integer id;

    private Integer usuarioId;
    private String nombreU;

    private Integer proveedorId;
    private String proveedorN;

    private LocalDate fechaCompra;

    private BigDecimal totalCompra;

    private String metodoPago;

    private String estado;

    private LocalDateTime fechaCreacion;

    private LocalDateTime fechaModificacion;

    private List<DetalleCompraResponseDto> detalles;

    public static CompraResponseDTO fromEntity(Compra c) {

        List<DetalleCompraResponseDto> detalles = c.getDetalles().stream()
                .map(DetalleCompraResponseDto::fromEntity)
                .toList();

        return CompraResponseDTO.builder()
                .id(c.getId())
                .usuarioId(c.getUsuario().getId())
                .nombreU(c.getUsuario().getNombre())
                .proveedorId(c.getProveedor().getId())
                .proveedorN(c.getProveedor().getNombre())
                .fechaCompra(c.getFechaCompra())
                .totalCompra(c.getTotalCompra())
                .metodoPago(c.getMetodoPago())
                .estado(c.getEstado())
                .detalles(detalles)
                .fechaCreacion(c.getFechaCreacion())
                .fechaModificacion(c.getFechaModificacion())
                .build();

    }

}
