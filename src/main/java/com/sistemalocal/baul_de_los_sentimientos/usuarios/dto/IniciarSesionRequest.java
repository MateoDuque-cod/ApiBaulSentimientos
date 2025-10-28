package com.sistemalocal.baul_de_los_sentimientos.usuarios.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IniciarSesionRequest {

    private String userLog;
    private String contrasena;

}
