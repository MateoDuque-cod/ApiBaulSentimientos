package com.sistemalocal.baul_de_los_sentimientos.inventario.entities.idscompuestas;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class ProductoCategoriaId implements Serializable {

    @Column(name = "producto_id")
    private Integer productoId;

    @Column(name = "categoria_id")
    private Integer categoriaId;


    // PARA ESTOS METODOS PODRIA USAR TAMBIEN @EqualsAndHashCode
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ProductoCategoriaId that = (ProductoCategoriaId) o;
        return Objects.equals(productoId, that.productoId) &&
                Objects.equals(categoriaId, that.categoriaId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productoId, categoriaId);
    }

}