package com.sistemalocal.baul_de_los_sentimientos.security.auth.dto;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.TipoRol;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponseDto {

  private String token;
  private String tipoToken;
  private String nombreUsuario;
  private String nombre;
  private TipoRol rol;
}
