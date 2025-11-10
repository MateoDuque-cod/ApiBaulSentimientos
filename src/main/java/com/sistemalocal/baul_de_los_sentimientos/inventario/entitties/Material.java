package com.sistemalocal.baul_de_los_sentimientos.inventario.entitties;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Table(name = "material")
@PrimaryKeyJoinColumn(name = "categoria_id")
public class Material extends Categoria{

    public Material(TipoCategoria tipoCategoria){

        super();
        this.setTipoCategoria(tipoCategoria);
    }
        
}
