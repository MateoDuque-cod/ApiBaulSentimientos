package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import java.util.List;
import java.util.Optional;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;


public interface UsuarioServiceInterface {

    Usuario iniciarSesion(String nombreUsuario,  String contrasena);

    Optional<Usuario> buscarUsuarioPorId(Integer id);

    Usuario registrarUsuario(Usuario usuario,String rol, Usuario usuarioLogueado);

    Usuario actualizarUsuario(Integer id, Usuario usuario, Usuario usuarioLogueado);

    Usuario cambiarEstadoUsuario(Integer id,boolean nuevoEstado,  Usuario usuarioLogueado);

    List<Usuario> listarUsuarios( Usuario usuarioLogueado);

}
