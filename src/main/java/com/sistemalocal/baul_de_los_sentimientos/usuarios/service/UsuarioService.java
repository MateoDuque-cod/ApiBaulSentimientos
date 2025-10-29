package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.ActualizarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.RegistrarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRepository;

import jakarta.transaction.Transactional;

@Service
public class UsuarioService implements UsuarioServiceInterface {

    public static final String ADMIN = "ADMIN";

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
    public Usuario registrarUsuario(RegistrarUsuarioDto registrarDto, Usuario usuarioLogueado) {

        if (registrarDto == null) {

            throw new IllegalArgumentException("Los datos de registro no pueden ser nulos.");
        }

        if (!usuarioRolService.tieneRol(usuarioLogueado, ADMIN)) {

            throw new SecurityException("No tienes permiso para registrar usuarios.");
        }

        if (registrarDto.getNombreUsuario() == null || registrarDto.getNombreUsuario().trim().isEmpty()) {

            throw new IllegalArgumentException("Error: El campo de usuario no puede estar vacío.");
        }

        if (usuarioRepository.existsByNombreUsuario(registrarDto.getNombreUsuario().trim())) {

            throw new IllegalArgumentException("El usuario '" + registrarDto.getNombreUsuario() + "' ya existe.");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(registrarDto.getNombre());
        usuario.setNombreUsuario(registrarDto.getNombreUsuario().trim());

        if (registrarDto.getContrasena() != null && !registrarDto.getContrasena().isEmpty()) {
            
            usuario.setContrasena(passwordEncoder.encode(registrarDto.getContrasena()));
        }

        Usuario nuevoUsuario = usuarioRepository.save(usuario);
        usuarioRolService.asignarRolUsuario(nuevoUsuario, registrarDto.getRol());

        return nuevoUsuario;
    }

    @Override
    @Transactional
    public Usuario actualizarUsuario(Integer id, ActualizarUsuarioDto actualizarDto, Usuario usuarioLogueado) {

        if (!usuarioRolService.tieneRol(usuarioLogueado, ADMIN)) {

            throw new SecurityException("No tienes permiso para actualizar usuarios.");
        }

        Usuario usuarioExistente = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario con id: " + id + " no encontrado."));

        if (actualizarDto.getNombre() != null) {

            usuarioExistente.setNombre(actualizarDto.getNombre());
        }

        if (actualizarDto.getNombreUsuario() != null 
            && !actualizarDto.getNombreUsuario().isEmpty()
            && !actualizarDto.getNombreUsuario().equals(usuarioExistente.getNombreUsuario())) {

            if (usuarioRepository.existsByNombreUsuarioAndIdNot(actualizarDto.getNombreUsuario().trim(), id)) {

                throw new IllegalArgumentException("El usuario '" + actualizarDto.getNombreUsuario() + "' ya existe.");
            }

            usuarioExistente.setNombreUsuario(actualizarDto.getNombreUsuario().trim());
        }

        if (actualizarDto.getContrasena() != null && !actualizarDto.getContrasena().trim().isEmpty()) {

            usuarioExistente.setContrasena(passwordEncoder.encode(actualizarDto.getContrasena()));
        }

        usuarioExistente.setActivo(actualizarDto.isActivo());

        return usuarioRepository.save(usuarioExistente);
    }

    @Override
    @Transactional
    public Usuario cambiarEstadoUsuario(Integer id, boolean nuevoEstado, Usuario usuarioLogueado) {

        if (!usuarioRolService.tieneRol(usuarioLogueado, ADMIN)) {

            throw new SecurityException("No tienes permiso para cambiar el estado de los usuarios.");
        }

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario con id: " + id + " no encontrado"));

        usuario.setActivo(nuevoEstado);

        return usuarioRepository.save(usuario);
    }

    @Override
    public List<Usuario> listarUsuarios(Usuario usuarioLogueado) {

        if (!usuarioRolService.tieneRol(usuarioLogueado, ADMIN)) {

            throw new SecurityException("No tienes permiso para ver la lista de usuarios.");
        }

        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario) {

        return usuarioRepository.findByNombreUsuario(nombreUsuario);
    }

}