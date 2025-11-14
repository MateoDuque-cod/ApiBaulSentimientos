package com.sistemalocal.baul_de_los_sentimientos.usuarios.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.ActualizarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.RegitrarRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.UsuarioResponseDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.service.UsuarioService;

import jakarta.persistence.EntityNotFoundException;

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
    public ResponseEntity<UsuarioResponseDto> registrarUsuario(@RequestBody RegitrarRequestDTO requestDTO) {
        UsuarioResponseDto usuarioCreado = usuarioService.registrarUsuario(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioCreado);
    }

    @Override
    public ResponseEntity<UsuarioResponseDto> buscarUsuarioPorId( int id) {
        UsuarioResponseDto usuario = usuarioService.buscarUsuarioPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("El usuario con id ["+ id +"] no encontrado."));
        return ResponseEntity.ok(usuario);
    }

    @Override
    public ResponseEntity<UsuarioResponseDto> actualizarUsuario( int id,@RequestBody  ActualizarUsuarioDto requestDTO) {
                UsuarioResponseDto usuarioActualizado = usuarioService.actualizarUsuario(id,  requestDTO);
        return ResponseEntity.ok(usuarioActualizado);
    }

    @Override
    public ResponseEntity<UsuarioResponseDto> cambiarEstadoUsuario( int id,@RequestParam("nuevoEstado") boolean nuevoEstado) {
        UsuarioResponseDto usuario = usuarioService.cambiarEstadoUsuario(id, nuevoEstado);
        return ResponseEntity.ok(usuario);
    }

    @Override
    public ResponseEntity<List<UsuarioResponseDto>> getAllUsuarios() {
        List<UsuarioResponseDto> lista = usuarioService.listarUsuarios();
        return ResponseEntity.ok(lista);
    }

    @Override
    public ResponseEntity<UsuarioResponseDto> buscarPorNombreUsuario(@PathVariable("nombreUsuario") String nombreUsuario) {
        UsuarioResponseDto usuario = usuarioService.buscarPorNombreUsuario(nombreUsuario)
        .orElseThrow(() -> new EntityNotFoundException("El Usuario [ "+ nombreUsuario +" ] no existe."));
        return ResponseEntity.ok(usuario);
    }

}