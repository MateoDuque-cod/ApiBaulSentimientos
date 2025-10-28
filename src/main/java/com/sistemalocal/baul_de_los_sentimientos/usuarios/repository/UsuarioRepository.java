package com.sistemalocal.baul_de_los_sentimientos.usuarios.repository;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByNombreUsuario(String nombreUsuario);
    
    boolean existsByNombreUsuario(String nombreUsuario);

    boolean existsByNombreUsuarioAndIdNot(String nombreUsuario, Integer id); // RN-018 en actualización
    
    List<Usuario> findByActivoTrue(); // RN-021 - usuarios activos
}
