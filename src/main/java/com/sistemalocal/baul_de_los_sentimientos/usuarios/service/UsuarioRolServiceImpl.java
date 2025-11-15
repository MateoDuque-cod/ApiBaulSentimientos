package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.AsignarRolRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.UsuarioRol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRepository;

@Service
@Transactional
public class UsuarioRolServiceImpl implements UsuarioRolService {

    private final UsuarioRepository usuarioRepository;
    private final RolService rolService;

    public UsuarioRolServiceImpl(RolService rolService, UsuarioRepository usuarioRepository) {

        this.rolService = rolService;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public void asignarRolUsuario(AsignarRolRequestDTO asignarRolDto) {

        Usuario usuario = usuarioRepository.findById(Objects.requireNonNull(asignarRolDto.getUsuarioId()))
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el usuario con ID: " + asignarRolDto.getUsuarioId()));

        Rol rol = rolService.buscarPorTipoRol(asignarRolDto.getTipoRol());

        boolean yaTieneRol = usuario.getUsuarioRoles().stream()
                .anyMatch(ur -> ur.getRol().getId().equals(rol.getId()));
        
        if (yaTieneRol) {
            throw new IllegalArgumentException("El usuario ya tiene asignado el rol: " + 
                                        asignarRolDto.getTipoRol());
        }
        
        usuario.agregarRol(rol);
        usuarioRepository.save(usuario);

    }

    @Override
    public List<Rol> obtenerRolesDeUsuario(Integer usuarioId) {
        Usuario usuario = usuarioRepository.findByIdWithRoles(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontro el usuario con el ID: " + usuarioId));
        return usuario.getUsuarioRoles().stream().map(UsuarioRol::getRol).toList();
    }

}
