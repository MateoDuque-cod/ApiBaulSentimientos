package com.sistemalocal.baul_de_los_sentimientos.inventario.entities;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.idscompuestas.ProductoComponeId;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "producto_compone")
public class ProductoCompone {

    @EmbeddedId
    private ProductoComponeId id;

    @Column(name = "cantidad")
    private int cantidad;

    @ManyToOne
    @MapsId("prodComboId")
    @JoinColumn(name = "prod_combo_id")
    private Producto combo;

    @ManyToOne
    @MapsId("productoId")
    @JoinColumn(name = "producto_id")
    private Producto producto;

}
