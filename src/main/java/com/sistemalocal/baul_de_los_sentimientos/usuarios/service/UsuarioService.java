package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.*;

import java.util.List;
import java.util.Optional;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;


public interface UsuarioService {

    Optional<Usuario> buscarUsuarioPorId(Integer id);

    Usuario registrarUsuario(RegistrarUsuarioDto registrarDto);

    Usuario actualizarUsuario(Integer id, ActualizarUsuarioDto actualizarDto);

    Usuario cambiarEstadoUsuario(Integer id, boolean nuevoEstado);

    List<Usuario> listarUsuarios();

    Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario);

    Optional<UsuarioResponseDto> buscarUsuarioPorIdDto(Integer id);

    UsuarioResponseDto registrarUsuarioYRetornarDto(RegistrarUsuarioDto registrarDto);

    UsuarioResponseDto actualizarUsuarioYRetornarDto(Integer id, ActualizarUsuarioDto actualizarDto);

    UsuarioResponseDto cambiarEstadoUsuarioYRetornarDto(Integer id, boolean nuevoEstado);

    List<UsuarioResponseDto> listarUsuariosDto();

    Optional<UsuarioResponseDto> buscarPorNombreUsuarioDto(String nombreUsuario);

}
