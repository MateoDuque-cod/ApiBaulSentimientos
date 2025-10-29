package com.sistemalocal.baul_de_los_sentimientos.usuarios.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.ActualizarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.LoginDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.RegistrarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.service.UsuarioRolServiceInterface;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.service.UsuarioServiceInterface;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController implements UsuarioAPI {

    private static final String USUARIO_NO_ENCONTRADO = "Usuario logueado no encontrado.";

    private final UsuarioServiceInterface usuarioServiceInt;
    private final UsuarioRolServiceInterface usuarioRolService;

    public UsuarioController(UsuarioServiceInterface usuarioServiceInt, UsuarioRolServiceInterface usuarioRolService) {
        this.usuarioServiceInt = usuarioServiceInt;
        this.usuarioRolService = usuarioRolService;
    }

    @Override
    public ResponseEntity<Usuario> iniciarSesion(LoginDto loginDto) {

        try {
            Usuario usuario = usuarioServiceInt.iniciarSesion(loginDto.getNombreUsuario(),
                    loginDto.getContrasena());
            return ResponseEntity.ok(usuario);
        }

        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }

        catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @Override
    public ResponseEntity<Usuario> registrarUsuario(RegistrarUsuarioDto registrarDto, int idUsuarioLogueado) {

        try {

            Usuario usuarioLogueado = usuarioServiceInt.buscarUsuarioPorId(idUsuarioLogueado)
                    .orElseThrow(() -> new SecurityException(USUARIO_NO_ENCONTRADO));

            Usuario usuarioCreado = usuarioServiceInt.registrarUsuario(registrarDto, usuarioLogueado);

            return ResponseEntity.status(HttpStatus.CREATED).body(usuarioCreado);

        } catch (SecurityException e) {

            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();

        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Override
    public ResponseEntity<Usuario> buscarUsuarioPorId(int id, int idUsuarioLogueado) {

        try {
            Usuario usuarioLogueado = usuarioServiceInt.buscarUsuarioPorId(idUsuarioLogueado)
                    .orElseThrow(() -> new SecurityException(USUARIO_NO_ENCONTRADO));

            
            if (!usuarioRolService.tieneRol(usuarioLogueado, "ADMIN")) {
                throw new SecurityException("No tienes permiso para buscar usuarios.");
            }

            Usuario usuario = usuarioServiceInt.buscarUsuarioPorId(id)
                    .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado."));

            return ResponseEntity.ok(usuario);

        } catch (SecurityException e) {

            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        } catch (IllegalArgumentException e) {

            return ResponseEntity.notFound().build();
        }
    }

    @Override
    public ResponseEntity<Usuario> actualizarUsuario(int id, ActualizarUsuarioDto actualizarDto, int idUsuarioLogueado) {

        try {
            Usuario usuarioLogueado = usuarioServiceInt.buscarUsuarioPorId(idUsuarioLogueado)
                    .orElseThrow(() -> new SecurityException(USUARIO_NO_ENCONTRADO));

            Usuario usuarioActualizado = usuarioServiceInt.actualizarUsuario(id, actualizarDto, usuarioLogueado);

            return ResponseEntity.ok(usuarioActualizado);

        } catch (SecurityException e) {

            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest().build();
        }
    }

    @Override
    public ResponseEntity<Usuario> cambiarEstadoUsuario(int id, boolean activo, int idUsuarioLogueado) {

        try {
            Usuario usuarioLogueado = usuarioServiceInt.buscarUsuarioPorId(idUsuarioLogueado)
                    .orElseThrow(() -> new SecurityException(USUARIO_NO_ENCONTRADO));

            Usuario usuarioActualizado = usuarioServiceInt.cambiarEstadoUsuario(id, activo, usuarioLogueado);

            return ResponseEntity.ok(usuarioActualizado);
        } catch (SecurityException e) {

            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        } catch (RuntimeException e) {

            return ResponseEntity.notFound().build();
        }
    }

    @Override
    public ResponseEntity<List<Usuario>> getAllUsuarios(int idUsuarioLogueado) {

        try {
            Usuario usuarioLogueado = usuarioServiceInt.buscarUsuarioPorId(idUsuarioLogueado)
                    .orElseThrow(() -> new SecurityException(USUARIO_NO_ENCONTRADO));

            List<Usuario> usuarios = usuarioServiceInt.listarUsuarios(usuarioLogueado);

            return ResponseEntity.ok(usuarios);

        } catch (SecurityException e) {

            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

    }
}
