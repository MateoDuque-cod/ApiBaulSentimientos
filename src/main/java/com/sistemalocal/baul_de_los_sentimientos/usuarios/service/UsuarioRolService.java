package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import java.util.List;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.UsuarioRol;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRolRepository;

@Service
@Transactional
public class UsuarioRolService implements UsuarioRolServiceInterface {

    private final UsuarioRolRepository usuarioRolRepository;
    private final RolServiceInterface rolServiceInterface;

    public UsuarioRolService(UsuarioRolRepository usuarioRolRepository, RolServiceInterface rolServiceInterface) {
        this.usuarioRolRepository = usuarioRolRepository;
        this.rolServiceInterface = rolServiceInterface;
    }

    @Override
    public void asignarRolUsuario(Usuario usuario, String tipoRol) {

        Rol rol = rolServiceInterface.buscarRolPorTipo(tipoRol);

        if (rol == null) {

            throw new IllegalArgumentException("Rol " + tipoRol + "no encontrado.");
        }

        UsuarioRol usuarioRol = new UsuarioRol(usuario, rol);
        usuarioRolRepository.save(usuarioRol);
    }

    @Override
    public List<Rol> obtenerRolesDeUsuario(Usuario usuario) {
        
        return usuario.getUsuarioRol().stream().map(UsuarioRol::getRol).toList();
    }

    @Override
    public boolean tieneRol(Usuario usuario, String tipoRol) {

        return obtenerRolesDeUsuario(usuario).stream().anyMatch(rol -> rol.getTipoRol().equals(tipoRol));

    }

}
