package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import java.util.List;

import lombok.Data;

@Data
public class ProveedorRequestDTO {

    private String nombre;
    private String direccion;
    private String email;
    private Boolean activo;
    private List<String> telefonos;
}
