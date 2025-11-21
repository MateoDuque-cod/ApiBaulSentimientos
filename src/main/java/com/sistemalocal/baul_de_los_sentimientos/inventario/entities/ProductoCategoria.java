package com.sistemalocal.baul_de_los_sentimientos.inventario.entities;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.idscompuestas.ProductoCategoriaId;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;    


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "producto_categoria")
public class ProductoCategoria {

    @EmbeddedId
    private ProductoCategoriaId id;

    @ManyToOne
    @MapsId("productoId")
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @ManyToOne
    @MapsId("categoriaId")
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
}
