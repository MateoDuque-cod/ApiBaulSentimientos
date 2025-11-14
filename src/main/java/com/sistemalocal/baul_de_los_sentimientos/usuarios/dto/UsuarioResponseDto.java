package com.sistemalocal.baul_de_los_sentimientos.usuarios.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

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
    private List<String> rol;
    
    public static UsuarioResponseDto fromEntity(Usuario usuario) {
        
        return UsuarioResponseDto.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .nombreUsuario(usuario.getNombreUsuario())
                .fechaCreacion(usuario.getFechaCreacion())
                .activo(usuario.isActivo())
                .rol(usuario.getRoles())
                .build();
    }
}