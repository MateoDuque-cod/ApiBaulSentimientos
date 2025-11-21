package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Proveedor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProveedorResponseDTO {

    private Integer id;
    private String nombre;
    private String direccion;
    private Boolean activo;
    private String email;
    private List<String> telefonos;
    private LocalDateTime fechaCreacion;

    public static ProveedorResponseDTO fromEntity(Proveedor p) {

        List<String> tels = Optional.ofNullable(p.getTelefonos())
                .filter(list -> !list.isEmpty())
                .map(list -> list.get(0))
                .map(t -> List.of(t.getNum1(), t.getNum2(), t.getNum3()).stream()
                        .filter(num -> num != null && !num.isBlank())
                        .collect(Collectors.toList()))
                .orElse(new ArrayList<>());

        return ProveedorResponseDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .direccion(p.getDireccion())
                .activo(p.getActivo())
                .email(p.getEmail())
                .telefonos(tels)
                .fechaCreacion(p.getFechaCreacion())
                .build();
    }

}
