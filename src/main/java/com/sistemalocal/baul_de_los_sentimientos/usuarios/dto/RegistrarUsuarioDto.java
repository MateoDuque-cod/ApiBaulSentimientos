package com.sistemalocal.baul_de_los_sentimientos.usuarios.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegistrarUsuarioDto {

    private String nombre;
    private String nombreUsuario;
    private String contrasena;
    private String rol;

}
