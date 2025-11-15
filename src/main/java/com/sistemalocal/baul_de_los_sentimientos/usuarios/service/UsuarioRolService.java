package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.AsignarRolRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;

import java.util.List;

public interface UsuarioRolService {

    void asignarRolUsuario(AsignarRolRequestDTO asignarRolDto);

    List<Rol> obtenerRolesDeUsuario(Integer usuarioId);

}

