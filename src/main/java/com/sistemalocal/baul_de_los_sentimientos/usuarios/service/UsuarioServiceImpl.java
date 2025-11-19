package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.UsuarioRequestDTO;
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
    public UsuarioResponseDto registrarUsuario(UsuarioRequestDTO requestDTO) {

        usuarioValidator.validarRegistro(requestDTO);

        Usuario u = new Usuario();
        u.setNombre(requestDTO.getNombre());
        u.setNombreUsuario(requestDTO.getNombreUsuario().trim().toUpperCase());
        u.setActivo(true);

        if (requestDTO.getContrasena() != null && !requestDTO.getContrasena().isEmpty()) {
            u.setContrasena(passwordEncoder.encode(requestDTO.getContrasena()));
        }
        Rol rol = rolService.buscarPorTipoRol(requestDTO.getRol());

        u.agregarRol(rol);

        Usuario usuarioSave = usuarioRepository.save(u);

        return UsuarioResponseDto.fromEntity(usuarioSave);
    }

    @Override
    @Transactional
    public UsuarioResponseDto actualizarUsuario(Integer id, UsuarioRequestDTO requestDTO) {

        Usuario u = usuarioRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new IllegalArgumentException("Usuario con id: " + id + " no encontrado."));

        usuarioValidator.validarActualizacion(id, requestDTO, u);

        if (requestDTO.getNombre() != null) {

            u.setNombre(requestDTO.getNombre());

        }

        if (requestDTO.getNombreUsuario() != null && !requestDTO.getNombreUsuario().isBlank()) {

            String nuevoNombreUsuario = requestDTO.getNombreUsuario().trim().toUpperCase();
            u.setNombreUsuario(nuevoNombreUsuario);
        }

        if (requestDTO.getContrasena() != null && !requestDTO.getContrasena().trim().isEmpty()) {
            u.setContrasena(passwordEncoder.encode(requestDTO.getContrasena()));
        }

        if (requestDTO.getActivo() != null) {
            u.setActivo(requestDTO.getActivo());
        }

        Usuario usuarioSave = usuarioRepository.save(Objects.requireNonNull(u));

        return UsuarioResponseDto.fromEntity(usuarioSave);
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