package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRepository;

import jakarta.transaction.Transactional;

@Service
public class UsuarioService implements UsuarioServiceInterface {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioRolServiceInterface usuarioRolService;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder,
            UsuarioRolServiceInterface usuarioRolService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.usuarioRolService = usuarioRolService;
    }

    @Override
    public Usuario iniciarSesion(String nombreU, String contrasena) {
        if (nombreU == null || nombreU.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese un nombre de usuario.");
        }

        if (contrasena == null || contrasena.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese la contraseña.");
        }

        Usuario usuario = usuarioRepository.findByNombreUsuario(nombreU.trim())
                .orElseThrow(() -> new IllegalArgumentException("Usuario o contraseña incorrectos."));

        if (!usuario.isActivo()) {
            throw new IllegalStateException("Usuario inactivo. No puede iniciar sesión.");
        }

        if (!passwordEncoder.matches(contrasena, usuario.getContrasena())) {
            throw new IllegalArgumentException("Usuario o contraseña incorrectos.");
        }

        return usuario;
    }

    @Override
    public Optional<Usuario> buscarUsuarioPorId(Integer id) {
        return usuarioRepository.findById(id);
    }

    @Override
    @Transactional
    public Usuario registrarUsuario(Usuario usuario, String rol, Usuario usuarioLogueado) {
        if (!usuarioRolService.tieneRol(usuarioLogueado, "ADMIN")) {
            throw new SecurityException("No tienes permiso para registrar usuarios.");
        }

        // Validaciones
        if (usuario == null) {
            throw new IllegalArgumentException("Error: El usuario no puede ser nulo.");
        }
        if (usuario.getNombreUsuario() == null || usuario.getNombreUsuario().trim().isEmpty()) {
            throw new IllegalArgumentException("Error: El campo de usuario no puede estar vacío.");
        }
        if (usuarioRepository.existsByNombreUsuario(usuario.getNombreUsuario().trim())) {
            throw new IllegalArgumentException("El usuario '" + usuario.getNombreUsuario() + "' ya existe.");
        }

        // Encriptar contraseña ANTES de guardar
        if (usuario.getContrasena() != null && !usuario.getContrasena().isEmpty()) {
            usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        }

        // Guardar usuario
        Usuario nuevoUsuario = usuarioRepository.save(usuario);

        // Asignar rol - si falla, se revierte todo (transacción)
        usuarioRolService.asignarRolUsuario(nuevoUsuario, rol);

        return nuevoUsuario;
    }

    @Override
    @Transactional
    public Usuario actualizarUsuario(Integer id, Usuario usuario, Usuario usuarioLogueado) {
        if (!usuarioRolService.tieneRol(usuarioLogueado, "ADMIN")) {
            throw new SecurityException("No tienes permiso para actualizar usuarios.");
        }

        Usuario usuarioExistente = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario con id: " + id + " no encontrado."));

        if (usuario.getNombre() != null) {
            usuarioExistente.setNombre(usuario.getNombre());
        }

        if (usuario.getNombreUsuario() != null && !usuario.getNombreUsuario().isEmpty()
                && !usuario.getNombreUsuario().equals(usuarioExistente.getNombreUsuario())) {

            // ✅ AGREGAR validación username único (RN-018)
            if (usuarioRepository.existsByNombreUsuarioAndIdNot(usuario.getNombreUsuario().trim(), id)) {
                throw new IllegalArgumentException("El usuario '" + usuario.getNombreUsuario() + "' ya existe.");
            }

            usuarioExistente.setNombreUsuario(usuario.getNombreUsuario().trim());
        }

        if (usuario.getContrasena() != null && !usuario.getContrasena().trim().isEmpty()) {
            usuarioExistente.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        }

        usuarioExistente.setActivo(usuario.isActivo());

        return usuarioRepository.save(usuarioExistente);
    }

    @Override
    @Transactional
    public Usuario cambiarEstadoUsuario(Integer id, boolean nuevoEstado, Usuario usuarioLogueado) {
        if (!usuarioRolService.tieneRol(usuarioLogueado, "ADMIN")) {
            throw new SecurityException("No tienes permiso para cambiar el estado de los usuarios.");
        }

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario con id: " + id + " no encontrado"));

        usuario.setActivo(nuevoEstado);

        return usuarioRepository.save(usuario);
    }

    @Override
    public List<Usuario> listarUsuarios(Usuario usuarioLogueado) {
        if (!usuarioRolService.tieneRol(usuarioLogueado, "ADMIN")) {
            throw new SecurityException("No tienes permiso para ver la lista de usuarios.");
        }

        return usuarioRepository.findAll();
    }

}