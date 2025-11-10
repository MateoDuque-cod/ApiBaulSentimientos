package com.sistemalocal.baul_de_los_sentimientos.usuarios.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.ActualizarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.RegistrarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.UsuarioResponseDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.service.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@PreAuthorize("hasRole('ADMIN')")
public class UsuarioController implements UsuarioAPI {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Override
    public ResponseEntity<UsuarioResponseDto> registrarUsuario(@RequestBody RegistrarUsuarioDto registrarDto) {
        UsuarioResponseDto usuarioCreado = usuarioService.registrarUsuarioYRetornarDto(registrarDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioCreado);
    }

    @Override
    public ResponseEntity<UsuarioResponseDto> buscarUsuarioPorId(int id) {
        UsuarioResponseDto usuario = usuarioService.buscarUsuarioPorIdDto(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        return ResponseEntity.ok(usuario);
    }

    @Override
    public ResponseEntity<UsuarioResponseDto> actualizarUsuario(int id, @RequestBody ActualizarUsuarioDto actualizarDto) {
        UsuarioResponseDto usuarioActualizado = usuarioService.actualizarUsuarioYRetornarDto(id, actualizarDto);
        return ResponseEntity.ok(usuarioActualizado);
    }

    @Override
    public ResponseEntity<UsuarioResponseDto> cambiarEstadoUsuario(int id, @RequestParam boolean activo) {
        UsuarioResponseDto usuario = usuarioService.cambiarEstadoUsuarioYRetornarDto(id, activo);
        return ResponseEntity.ok(usuario);
    }

    @Override
    public ResponseEntity<List<UsuarioResponseDto>> getAllUsuarios() {
        List<UsuarioResponseDto> response = usuarioService.listarUsuariosDto();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<UsuarioResponseDto> buscarPorNombreUsuario(String nombreUsuario) {
        UsuarioResponseDto usuario = usuarioService.buscarPorNombreUsuarioDto(nombreUsuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        return ResponseEntity.ok(usuario);
    }

}