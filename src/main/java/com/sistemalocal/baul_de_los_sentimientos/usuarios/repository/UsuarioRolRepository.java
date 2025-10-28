package com.sistemalocal.baul_de_los_sentimientos.usuarios.repository;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.UsuarioRol;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioRolRepository extends JpaRepository<UsuarioRol, Integer> {

    List<UsuarioRol> findByUsuario(Usuario usuario);

    List<UsuarioRol> findByRol(Rol rol);
    
    
}


