package com.sistemalocal.baul_de_los_sentimientos.usuarios.dto;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.TipoRol;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AsignarRolRequestDTO {

    private Integer usuarioId;
    private TipoRol tipoRol;

}
