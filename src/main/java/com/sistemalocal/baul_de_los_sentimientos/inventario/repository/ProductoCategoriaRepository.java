package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.ProductoCategoria;

@Repository
public interface ProductoCategoriaRepository extends JpaRepository<ProductoCategoria, Integer> {

    List<ProductoCategoria> findByProductoId(Integer productoId);

    List<ProductoCategoria> findByCategoriaId(Integer categoriaId);

    void deleteByProductoId(Integer productoId);
}
