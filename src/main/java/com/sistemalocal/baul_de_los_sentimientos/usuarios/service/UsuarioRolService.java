package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import com.sistemalocal.baul_de_los_sentimientos.security.auth.dto.AsignarRolDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;

import java.util.List;

public interface UsuarioRolService {

    void asignarRolUsuario(AsignarRolDto asignarRolDto);

    List<Rol> obtenerRolesDeUsuario(Integer usuarioId);

}

