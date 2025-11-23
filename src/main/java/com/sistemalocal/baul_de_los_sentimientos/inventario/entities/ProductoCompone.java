package com.sistemalocal.baul_de_los_sentimientos.inventario.entities;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "producto_compone")
public class ProductoCompone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "cantidad", nullable = false)
    private int cantidad;

    @ManyToOne(optional = false)
    @JoinColumn(name = "prod_combo_id", nullable = false)
    private Producto combo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;   
}
