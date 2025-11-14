package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.ActualizarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.RegitrarRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.UsuarioResponseDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRepository;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.validators.UsuarioValidator;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final RolService rolService;
    private final UsuarioValidator usuarioValidator;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder,
            RolService rolService, UsuarioValidator usuarioValidator) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.rolService = rolService;
        this.usuarioValidator = usuarioValidator;
    }

    // @Override indica que este metodo se implementa de uno definido en la interfaz
    // @Transactional es para MODIFICACIONES en la base de datos
    // @Transactional(readOnly = true) es para OPTIMIZAR consultas en la base de
    // datos

    @Override
    @Transactional
    public UsuarioResponseDto registrarUsuario(RegitrarRequestDTO registrarDto) {

        usuarioValidator.validarRegistro(registrarDto);

        Usuario usuario = new Usuario();
        usuario.setNombre(registrarDto.getNombre());
        usuario.setNombreUsuario(registrarDto.getNombreUsuario().trim().toLowerCase());
        usuario.setActivo(true);

        if (registrarDto.getContrasena() != null && !registrarDto.getContrasena().isEmpty()) {
            usuario.setContrasena(passwordEncoder.encode(registrarDto.getContrasena()));
        }

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        Rol rol = rolService.buscarPorTipoRol(registrarDto.getRol());

        usuario.agregarRol(rol);

        return UsuarioResponseDto.fromEntity(usuarioGuardado);
    }

    @Override
    @Transactional
    public UsuarioResponseDto actualizarUsuario(Integer id, ActualizarUsuarioDto actualizarDto) {

        Usuario usuarioExistente = usuarioRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new IllegalArgumentException("Usuario con id: " + id + " no encontrado."));

        usuarioValidator.validarActualizacion(id, actualizarDto, usuarioExistente);

        if (actualizarDto.getNombre() != null) {
            usuarioExistente.setNombre(actualizarDto.getNombre());
        }

        if (actualizarDto.getNombreUsuario() != null && !actualizarDto.getNombreUsuario().isBlank()) {

            String nuevoNombreUsuario = actualizarDto.getNombreUsuario().trim().toLowerCase();
            usuarioExistente.setNombreUsuario(nuevoNombreUsuario);
        }

        if (actualizarDto.getContrasena() != null && !actualizarDto.getContrasena().trim().isEmpty()) {
            usuarioExistente.setContrasena(passwordEncoder.encode(actualizarDto.getContrasena()));
        }

        usuarioExistente.setActivo(actualizarDto.isActivo());

        Usuario usuarioGuardado = usuarioRepository.save(usuarioExistente);

        return UsuarioResponseDto.fromEntity(usuarioGuardado);
    }

    @Override
    @Transactional
    public UsuarioResponseDto cambiarEstadoUsuario(Integer id, boolean nuevoEstado) {
        Usuario usuario = usuarioRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new IllegalArgumentException("Usuario con id: " + id + " no encontrado"));

        usuario.setActivo(nuevoEstado);

        Usuario usuarioActualizado = usuarioRepository.save(usuario);

        return UsuarioResponseDto.fromEntity(usuarioActualizado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioResponseDto> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(UsuarioResponseDto::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UsuarioResponseDto> buscarPorNombreUsuario(String nombreUsuario) {

        return usuarioRepository.findByNombreUsuarioWithRoles(nombreUsuario)
                .map(UsuarioResponseDto::fromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UsuarioResponseDto> buscarUsuarioPorId(Integer id) {
        return usuarioRepository.findByIdWithRoles(id)
                .map(UsuarioResponseDto::fromEntity);
    }

}