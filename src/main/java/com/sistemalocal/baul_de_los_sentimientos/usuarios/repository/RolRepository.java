package com.sistemalocal.baul_de_los_sentimientos.usuarios.repository;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RolRepository extends JpaRepository<Rol, Integer> {
    
    Rol findByTipoRol(String tipoRol);
}

