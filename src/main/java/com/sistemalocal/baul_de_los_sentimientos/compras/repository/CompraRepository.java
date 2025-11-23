package com.sistemalocal.baul_de_los_sentimientos.compras.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Compra;

@Repository
public interface CompraRepository extends JpaRepository<Compra, Integer> {

    boolean existsByProveedorId(Integer proveedorId);

    @Query("SELECT c FROM Compra c LEFT JOIN FETCH c.detalles WHERE c.id = :id")
    Optional<Compra> findByIdWithDetalles(@Param("id") Integer id);

    @Query("SELECT DISTINCT c FROM Compra c LEFT JOIN FETCH c.detalles")
    List<Compra> findAllWithDetalles();

}
