package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.ProductoCompone;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.idscompuestas.ProductoComponeId;

import java.util.List;

public interface ProductoComponeRepository extends JpaRepository<ProductoCompone, ProductoComponeId> {
    
    List<ProductoCompone> findByIdProdComboId(Integer prodComboId);
    

    List<ProductoCompone> findByIdProductoId(Integer productoId);
}
