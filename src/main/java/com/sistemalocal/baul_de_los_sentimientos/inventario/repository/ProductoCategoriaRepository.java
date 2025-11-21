package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.ProductoCategoria;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.idscompuestas.ProductoCategoriaId;

@Repository
public interface ProductoCategoriaRepository extends JpaRepository<ProductoCategoria, ProductoCategoriaId> {

    List<ProductoCategoria> findByProductoProductoId(Integer productoId);

    List<ProductoCategoria> findByCategoriaCategoriaId(Integer categoriaId);

}
