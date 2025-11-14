package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.*;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    UsuarioResponseDto registrarUsuario(RegitrarRequestDTO requestDTO); 

    UsuarioResponseDto actualizarUsuario(Integer id, ActualizarUsuarioDto requestDTO);

    UsuarioResponseDto cambiarEstadoUsuario(Integer id, boolean nuevoEstado);

    List<UsuarioResponseDto> listarUsuarios();

    Optional<UsuarioResponseDto> buscarPorNombreUsuario(String nombreUsuario);

    Optional<UsuarioResponseDto> buscarUsuarioPorId(Integer id);

}
