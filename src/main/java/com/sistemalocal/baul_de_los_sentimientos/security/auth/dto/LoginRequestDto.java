package com.sistemalocal.baul_de_los_sentimientos.security.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDto {


    private String nombreUsuario;
    private String contrasena;
}
