package com.sistemalocal.baul_de_los_sentimientos.usuarios.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.TipoRol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponseDto {
    private Integer id;
    private String nombre;
    private String nombreUsuario;
    private LocalDateTime fechaCreacion;
    private Boolean activo;
    private List<TipoRol> roles;
    
    public static UsuarioResponseDto fromEntity(Usuario u) {
        
        return UsuarioResponseDto.builder()
                .id(u.getId())
                .nombre(u.getNombre())
                .nombreUsuario(u.getNombreUsuario())
                .fechaCreacion(u.getFechaCreacion())
                .activo(u.getActivo())
                .roles(u.getRoles())
                .build();
    }
}