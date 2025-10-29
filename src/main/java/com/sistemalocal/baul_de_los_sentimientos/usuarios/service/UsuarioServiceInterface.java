package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import java.util.List;
import java.util.Optional;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.ActualizarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.RegistrarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;


public interface UsuarioServiceInterface {

    Usuario iniciarSesion(String nombreUsuario,  String contrasena);

    Optional<Usuario> buscarUsuarioPorId(Integer id);

    Usuario registrarUsuario(RegistrarUsuarioDto registrarDto, Usuario usuarioLogueado);

    Usuario actualizarUsuario(Integer id, ActualizarUsuarioDto actualizarDto, Usuario usuarioLogueado);

    Usuario cambiarEstadoUsuario(Integer id,boolean nuevoEstado,  Usuario usuarioLogueado);

    List<Usuario> listarUsuarios( Usuario usuarioLogueado);

    Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario);

}
