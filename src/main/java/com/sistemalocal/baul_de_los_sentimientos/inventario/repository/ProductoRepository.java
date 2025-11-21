package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Producto;


@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer>{

    boolean existById(Integer id);

    boolean existsByNombre(String nombre);
    
}
