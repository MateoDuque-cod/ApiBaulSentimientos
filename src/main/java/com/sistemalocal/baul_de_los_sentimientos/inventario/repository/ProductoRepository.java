package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    boolean existsByNombre(String nombre);
    
    @Query("SELECT p FROM Producto p LEFT JOIN FETCH p.productoCategorias pc LEFT JOIN FETCH pc.categoria WHERE p.id = :id")
    Optional<Producto> findByIdWithCategorias(@Param("id") Integer id);
    
    @Query("SELECT DISTINCT p FROM Producto p LEFT JOIN FETCH p.productoCategorias pc LEFT JOIN FETCH pc.categoria")
    List<Producto> findAllWithCategorias();

    @Query("SELECT DISTINCT p FROM Producto p WHERE EXISTS (SELECT 1 FROM ProductoCompone pc WHERE pc.combo = p)")
    List<Producto> findCombos();
    
    @Query("SELECT p FROM Producto p WHERE NOT EXISTS (SELECT 1 FROM ProductoCompone pc WHERE pc.combo = p OR pc.producto = p)")
    List<Producto> findProductosSimples();
}