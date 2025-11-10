package com.sistemalocal.baul_de_los_sentimientos.inventario.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "perecedero")
@PrimaryKeyJoinColumn(name = "categoria_id")
public class Perecedero extends Categoria{

    private LocalDateTime fechaVencimiento;


    public Perecedero(TipoCategoria tipoCategoria, LocalDateTime fechaVencimiento){

    super(tipoCategoria);
    this.fechaVencimiento = fechaVencimiento;
    }

}
