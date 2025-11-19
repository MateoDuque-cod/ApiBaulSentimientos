package com.sistemalocal.baul_de_los_sentimientos.compras.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Compra;

@Repository
public interface CompraRepository extends JpaRepository<Compra,Integer>{

    boolean existsByProveedorId(Integer proveedorId);


}
