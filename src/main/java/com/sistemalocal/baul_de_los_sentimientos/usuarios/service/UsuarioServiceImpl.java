package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.ActualizarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.RegistrarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.UsuarioResponseDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final RolService rolService;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder,
            RolService rolService) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.rolService = rolService;
    }

    // @Override es para indicar que este metodo implementa uno definido en la
    // interfaz
    // @Transactional es para moficaciones en la base de datos

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarUsuarioPorId(Integer id) {
        return usuarioRepository.findByIdWithRoles(id);
    }

    @Override
    @Transactional
    public Usuario registrarUsuario(RegistrarUsuarioDto registrarDto) {
        // Verifico si el nombre de usuario ya existe
        if (usuarioRepository.existsByNombreUsuario(registrarDto.getNombreUsuario().trim()))

        {
            throw new IllegalArgumentException("El usuario '" + registrarDto.getNombreUsuario() + "' ya existe.");
        }

        if (registrarDto.getRol() == null) {
            throw new IllegalArgumentException("El rol no puede ser nulo");
        }

        Rol rol = rolService.buscarPorTipoRol(registrarDto.getRol());

        // creo un nuevo usuario y lo seteo con los datos del DTO para enviarlo al
        // repositorio
        Usuario usuario = new Usuario();
        usuario.setNombre(registrarDto.getNombre());
        usuario.setNombreUsuario(registrarDto.getNombreUsuario().trim());
        usuario.setActivo(true);

        // valido que la contraseña no sea nula o vacía antes de codificarla
        if (registrarDto.getContrasena() != null && !registrarDto.getContrasena().isEmpty()) {
            usuario.setContrasena(passwordEncoder.encode(registrarDto.getContrasena()));
        }

        usuario.agregarRol(rol);

        return usuarioRepository.save(usuario);
    }

    @Override
    @Transactional
    public Usuario actualizarUsuario(Integer id, ActualizarUsuarioDto actualizarDto) {

        // verifico que el usuario exista
        Usuario usuarioExistente = usuarioRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new IllegalArgumentException("Usuario con id: " + id + " no encontrado."));

        // si lo encuentro actualizo los campos
        if (actualizarDto.getNombre() != null) {

            usuarioExistente.setNombre(actualizarDto.getNombre());
        }
        // valido si el nombre de usuario ya existe en otro usuario
        if (actualizarDto.getNombreUsuario() != null
                && !actualizarDto.getNombreUsuario().isEmpty()
                && !actualizarDto.getNombreUsuario().equals(usuarioExistente.getNombreUsuario())) {

            if (usuarioRepository.existsByNombreUsuarioAndIdNot(actualizarDto.getNombreUsuario().trim(), id)) {

                throw new IllegalArgumentException("El usuario '" + actualizarDto.getNombreUsuario() + "' ya existe.");
            }

            // actualizo el nombre de usuario
            usuarioExistente.setNombreUsuario(actualizarDto.getNombreUsuario().trim());
        }

        // valido y actualizo la contraseña si se da una nueva
        if (actualizarDto.getContrasena() != null && !actualizarDto.getContrasena().trim().isEmpty()) {

            usuarioExistente.setContrasena(passwordEncoder.encode(actualizarDto.getContrasena()));
        }

        usuarioExistente.setActivo(actualizarDto.isActivo());

        return usuarioRepository.save(usuarioExistente);
    }

    @Override
    @Transactional
    public Usuario cambiarEstadoUsuario(Integer id, boolean nuevoEstado) {
        Usuario usuario = usuarioRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new IllegalArgumentException("Usuario con id: " + id + " no encontrado"));

        usuario.setActivo(nuevoEstado);

        return usuarioRepository.save(usuario);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> listarUsuarios() {
        // Si necesitas los roles, crea un método findAllWithRoles en el repositorio con JOIN FETCH
        return usuarioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario) {
        return usuarioRepository.findByNombreUsuarioWithRoles(nombreUsuario);
    }

    @Transactional(readOnly = true)
    public Optional<UsuarioResponseDto> buscarUsuarioPorIdDto(Integer id) {
        return usuarioRepository.findByIdWithRoles(id)
                .map(UsuarioResponseDto::fromEntity);
    }

    @Transactional
    public UsuarioResponseDto registrarUsuarioYRetornarDto(RegistrarUsuarioDto registrarDto) {
        Usuario usuario = registrarUsuario(registrarDto);
        return UsuarioResponseDto.fromEntity(usuario);
    }

    @Transactional
    public UsuarioResponseDto actualizarUsuarioYRetornarDto(Integer id, ActualizarUsuarioDto actualizarDto) {
        Usuario usuario = actualizarUsuario(id, actualizarDto);
        return UsuarioResponseDto.fromEntity(usuario);
    }

    @Transactional
    public UsuarioResponseDto cambiarEstadoUsuarioYRetornarDto(Integer id, boolean nuevoEstado) {
        Usuario usuario = cambiarEstadoUsuario(id, nuevoEstado);
        return UsuarioResponseDto.fromEntity(usuario);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDto> listarUsuariosDto() {
        return usuarioRepository.findAll().stream()
                .map(UsuarioResponseDto::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<UsuarioResponseDto> buscarPorNombreUsuarioDto(String nombreUsuario) {
        return usuarioRepository.findByNombreUsuarioWithRoles(nombreUsuario)
                .map(UsuarioResponseDto::fromEntity);
    }

}