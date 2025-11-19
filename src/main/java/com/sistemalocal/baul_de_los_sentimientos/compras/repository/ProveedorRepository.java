package com.sistemalocal.baul_de_los_sentimientos.compras.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Proveedor;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Integer> {

    boolean existsByNombre(String nombre);

    boolean existsById(int id);

    boolean existsByEmail(String email);
}
