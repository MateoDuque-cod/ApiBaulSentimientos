package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Proveedor;
import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Telefono;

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
                List<String> numerosTelefono = new ArrayList<>();
                if (p.getTelefonos() != null) {
                        for (Telefono telefono : p.getTelefonos()) {
                                if (telefono.getNumero() != null && !telefono.getNumero().isBlank()) {
                                        numerosTelefono.add(telefono.getNumero());
                                }
                        }
                }

                return ProveedorResponseDTO.builder()
                                .id(p.getId())
                                .nombre(p.getNombre())
                                .direccion(p.getDireccion())
                                .activo(p.getActivo())
                                .email(p.getEmail())
                                .telefonos(numerosTelefono)
                                .fechaCreacion(p.getFechaCreacion())
                                .build();
        }
}