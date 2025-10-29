package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;

import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.User;

@Service
public class UsuarioCustomDetailService implements UserDetailsService {

    private final UsuarioServiceInterface usuarioServiceInt;

    public UsuarioCustomDetailService(@Lazy UsuarioServiceInterface usuarioServiceInt) {

        this.usuarioServiceInt = usuarioServiceInt;
    }

    @Override
    public UserDetails loadUserByUsername(String nombreUsuario) throws UsernameNotFoundException {
        Usuario usuario = usuarioServiceInt.buscarPorNombreUsuario(nombreUsuario)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + nombreUsuario));

        return User.builder()
                .username(usuario.getNombreUsuario())
                .password(usuario.getContrasena())
                .roles(usuario.getRoles().toArray(new String[0]))
                .disabled(!usuario.isActivo())
                .build();
    }

}
