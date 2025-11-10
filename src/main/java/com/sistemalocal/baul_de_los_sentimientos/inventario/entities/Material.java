package com.sistemalocal.baul_de_los_sentimientos.inventario.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "material")
@PrimaryKeyJoinColumn(name = "categoria_id")
public class Material extends Categoria{

    public Material(){}


    public Material(TipoCategoria tipoCategoria){

        super(tipoCategoria);
        
    }
        
}
