package com.sistemalocal.baul_de_los_sentimientos.inventario.entities;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "inventario")
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "inventario_id")
    private Integer id;

    @OneToOne
    @JoinColumn(name = "producto_id", unique = true, nullable = false)
    private Producto producto;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion = LocalDateTime.now();

    @Column(name = "stock_minimo")
    private int stockMinimo = 0;

    @Column(name = "stock_disponible")
    private int stockDisponible = 0;

    



}
