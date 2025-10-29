package com.sistemalocal.baul_de_los_sentimientos.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.service.UsuarioCustomDetailService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final UsuarioCustomDetailService usuarioCustomDetailService;

    public SecurityConfig(UsuarioCustomDetailService usuarioCustomDetailService) {
        this.usuarioCustomDetailService = usuarioCustomDetailService;
    }

    @Bean
    public PasswordEncoder encriptarContrasena() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)throws Exception{

        http.csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
            .requestMatchers("/usuarios/iniciar-sesion").permitAll()
            .requestMatchers("/usuarios/**").hasRole("ADMIN")
            .anyRequest().authenticated()

            ).userDetailsService(usuarioCustomDetailService);
            

        return http.build();
    }

}

