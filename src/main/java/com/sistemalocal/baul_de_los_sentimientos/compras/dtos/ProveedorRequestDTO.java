package com.sistemalocal.baul_de_los_sentimientos.compras.dtos;

import java.util.List;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProveedorRequestDTO {

    private String nombre;
    private String direccion;
    private String email;
    private Boolean activo;
     
    @Size(max = 3, message = "maximo 3 numeros de telefono.")
    private List<String> telefonos;
}
