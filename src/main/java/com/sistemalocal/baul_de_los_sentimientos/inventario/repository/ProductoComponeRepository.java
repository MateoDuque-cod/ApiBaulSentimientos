package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.ProductoCompone;

@Repository
public interface ProductoComponeRepository extends JpaRepository<ProductoCompone, Integer> {

    List<ProductoCompone> findByComboId(Integer comboId);

    List<ProductoCompone> findByProductoId(Integer productoId);

    boolean existsByComboIdAndProductoId(Integer comboId, Integer productoId);

    void deleteByComboIdAndProductoId(Integer comboId, Integer productoId);

    Optional<ProductoCompone> findByComboIdAndProductoId(Integer comboId, Integer productoId);
}
