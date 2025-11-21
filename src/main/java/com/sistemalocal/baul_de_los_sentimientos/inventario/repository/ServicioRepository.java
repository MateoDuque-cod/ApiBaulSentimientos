package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Servicio;

@Repository
public interface ServicioRepository  extends JpaRepository<Servicio, Integer>{

}
