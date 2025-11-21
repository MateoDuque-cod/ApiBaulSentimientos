package com.sistemalocal.baul_de_los_sentimientos.inventario.dtos;

import lombok.Data;

@Data
public class EntradaInventarioRequestDTO {

 
    
    private String producto;

    private Integer cantidad;

    private String motivo;

}
