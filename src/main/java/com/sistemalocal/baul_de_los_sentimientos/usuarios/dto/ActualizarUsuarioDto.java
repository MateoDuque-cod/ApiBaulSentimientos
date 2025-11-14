package com.sistemalocal.baul_de_los_sentimientos.usuarios.dto;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.TipoRol;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActualizarUsuarioDto {

    private String nombre;
    private String nombreUsuario;
    private String contrasena;
    private TipoRol rol;
    private Boolean activo;
}
