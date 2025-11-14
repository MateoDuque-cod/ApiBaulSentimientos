package com.sistemalocal.baul_de_los_sentimientos.usuarios.repository;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    @Query("select us from Usuario us left join fetch us.usuarioRoles " +
            "ur left join fetch ur.rol where us.nombreUsuario = :nombreUsuario")
    Optional<Usuario> findByNombreUsuarioWithRoles(@Param("nombreUsuario") String nombreUsuario);

    Optional<Usuario> findByNombreUsuario(String nombreUsuario);

    boolean existsByNombreUsuario(String nombreUsuario);

    boolean existsByNombreUsuarioAndIdNot(String nombreUsuario, Integer id); // RN-018

    List<Usuario> findByActivoTrue(); // RN-021

    @Query("select us from Usuario us left join fetch us.usuarioRoles ur left join fetch ur.rol where us.id = :id")
    Optional<Usuario> findByIdWithRoles(@Param("id") Integer id);

}
