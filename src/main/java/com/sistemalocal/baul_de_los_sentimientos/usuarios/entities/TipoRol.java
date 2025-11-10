package com.sistemalocal.baul_de_los_sentimientos.usuarios.entities;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum TipoRol {

    ADMIN,
    EMPLEADO;

    @JsonCreator
    public static TipoRol fromString(String value) {
        if (value == null)
            return null;
        try {
            return TipoRol.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Rol no valido: " + value + ". solo: ADMIN, EMPLEADO");
        }
    }

}
