package com.sistemalocal.baul_de_los_sentimientos.usuarios.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.IniciarSesionRequest;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.service.UsuarioServiceInterface;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController implements UsuarioAPI {

    private final UsuarioServiceInterface service;

    public UsuarioController(UsuarioServiceInterface service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<Usuario> iniciarSesion(IniciarSesionRequest iniciarSesionRequest) {

        try {
            Usuario usuario = service.iniciarSesion(iniciarSesionRequest.getUserLog(),
                    iniciarSesionRequest.getContrasena());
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
    public ResponseEntity<Usuario> registrarUsuario(Usuario usuario, String rol, int idUsuarioLogueado) {

        try {

            Usuario usuarioLogueado = service.buscarUsuarioPorId(idUsuarioLogueado)
                    .orElseThrow(() -> new SecurityException("Usuario logueado no encontrado."));

            Usuario usuarioCreado = service.registrarUsuario(usuario, rol, usuarioLogueado);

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
            Usuario usuarioLogueado = service.buscarUsuarioPorId(idUsuarioLogueado)
                    .orElseThrow(() -> new SecurityException("Usuario logueado no encontrado."));

            Usuario usuario = service.buscarUsuarioPorId(id)
                    .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado."));

            return ResponseEntity.ok(usuario);

        } catch (SecurityException e) {

            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        } catch (IllegalArgumentException e) {

            return ResponseEntity.notFound().build();
        }
    }

    @Override
    public ResponseEntity<Usuario> actualizarUsuario(int id, Usuario usuario, int idUsuarioLogueado) {

        try {
            Usuario usuarioLogueado = service.buscarUsuarioPorId(idUsuarioLogueado)
                    .orElseThrow(() -> new SecurityException("Usuario logueado no encontrado."));

            Usuario usuarioActualizado = service.actualizarUsuario(id, usuario, usuarioLogueado);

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
            Usuario usuarioLogueado = service.buscarUsuarioPorId(idUsuarioLogueado)
                    .orElseThrow(() -> new SecurityException("Usuario logueado no encontrado."));

            Usuario usuarioActualizado = service.cambiarEstadoUsuario(id, activo, usuarioLogueado);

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
            Usuario usuarioLogueado = service.buscarUsuarioPorId(idUsuarioLogueado)
                    .orElseThrow(() -> new SecurityException("Usuario logueado no encontrado."));

            List<Usuario> usuarios = service.listarUsuarios(usuarioLogueado);

            return ResponseEntity.ok(usuarios);
            
        } catch (SecurityException e) {

            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

    }
}
