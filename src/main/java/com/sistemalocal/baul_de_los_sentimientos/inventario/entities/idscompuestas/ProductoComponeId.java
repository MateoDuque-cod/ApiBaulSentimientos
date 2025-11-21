package com.sistemalocal.baul_de_los_sentimientos.inventario.entities.idscompuestas;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoComponeId implements Serializable {

    @Column(name = "prod_combo_id")
    private Integer prodComboId;

    @Column(name = "producto_id")
    private Integer productoId;

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        ProductoComponeId that = (ProductoComponeId) o;

        return Objects.equals(prodComboId, that.prodComboId) &&
                Objects.equals(productoId, that.productoId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prodComboId, productoId);
    }

}
