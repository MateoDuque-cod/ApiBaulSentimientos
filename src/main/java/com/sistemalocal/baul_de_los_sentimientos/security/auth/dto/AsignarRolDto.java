package com.sistemalocal.baul_de_los_sentimientos.security.auth.dto;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.TipoRol;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AsignarRolDto {

    private Integer usuarioId;
    private TipoRol tipoRol;

}
