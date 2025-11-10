package com.sistemalocal.baul_de_los_sentimientos.inventario.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "categoria")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Categoria {

    @Id
    @Column(name = "categoria_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "tipo")
    @Enumerated(EnumType.STRING)
    private TipoCategoria tipoCategoria;

    
    public Categoria(TipoCategoria tipoCategoria) {
        this.tipoCategoria = tipoCategoria;
    }

}
