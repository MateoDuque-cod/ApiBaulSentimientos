package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;

import java.util.List;

public interface UsuarioRolServiceInterface {

    void asignarRolUsuario(Usuario usuario, String tipoRol);

    List<Rol> obtenerRolesDeUsuario(Usuario usuario);

    boolean tieneRol(Usuario usuarioLogueado, String tipoRol);

}

