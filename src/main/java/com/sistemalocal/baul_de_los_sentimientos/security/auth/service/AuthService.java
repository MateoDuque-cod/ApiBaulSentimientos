package com.sistemalocal.baul_de_los_sentimientos.security.auth.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.sistemalocal.baul_de_los_sentimientos.security.auth.dto.AuthResponseDto;
import com.sistemalocal.baul_de_los_sentimientos.security.auth.dto.LoginRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.security.jwt.JwtUtilService;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.TipoRol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRepository;

@Service
public class AuthService {

    private final JwtUtilService jwtUtilService;
    private final UserDetailsService userDetailService;
    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;

    public AuthService(JwtUtilService jwtUtilService,
            UserDetailsService userDetailService,
            AuthenticationManager authenticationManager, UsuarioRepository usuarioRepository) {

        this.jwtUtilService = jwtUtilService;
        this.userDetailService = userDetailService;
        this.authenticationManager = authenticationManager;
        this.usuarioRepository = usuarioRepository;

    }

    public AuthResponseDto iniciarSesion(LoginRequestDto loginRequestDto) {

        // aqui autentico al usuario con el authenticationManager
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.getNombreUsuario(),
                loginRequestDto.getContrasena()));

        // cargo los detaller de usuario
        UserDetails userDetails = userDetailService.loadUserByUsername(loginRequestDto.getNombreUsuario());

        // genero el token
        String token = jwtUtilService.generarToken(userDetails);

        // trae informacion adicional del usuario
        Usuario usuario = usuarioRepository.findByNombreUsuarioWithRoles(
                loginRequestDto.getNombreUsuario())

                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        // obtengo el primer rol del usuario (asumiendo que tiene al menos uno)
        TipoRol rol = usuario.getUsuarioRoles().stream()
                .findFirst()
                .map(usuarioRol -> usuarioRol.getRol().getTipoRol())
                .orElseThrow(() -> new IllegalArgumentException("El usuario no tiene roles asignados"));

        return AuthResponseDto.builder()
                .token(token)
                .tipoToken("Bearer")
                .nombreUsuario(loginRequestDto.getNombreUsuario())
                .nombre(usuario.getNombre())
                .rol(rol)
                .build();
    }
}
