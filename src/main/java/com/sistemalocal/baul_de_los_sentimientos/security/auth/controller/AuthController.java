package com.sistemalocal.baul_de_los_sentimientos.security.auth.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalocal.baul_de_los_sentimientos.security.auth.dto.AuthResponseDto;
import com.sistemalocal.baul_de_los_sentimientos.security.auth.dto.LoginRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.security.auth.service.AuthService;

import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/auth")
public class AuthController implements AuthApi {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public ResponseEntity<AuthResponseDto> iniciarSesion(@RequestBody LoginRequestDto loginRequestDto) {

        AuthResponseDto response = authService.iniciarSesion(loginRequestDto);

        return ResponseEntity.ok(response);

    }
}