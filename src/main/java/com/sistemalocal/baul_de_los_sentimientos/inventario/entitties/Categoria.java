package com.sistemalocal.baul_de_los_sentimientos.inventario.entitties;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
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

}
