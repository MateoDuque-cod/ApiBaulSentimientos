package com.sistemalocal.baul_de_los_sentimientos.security.auth.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sistemalocal.baul_de_los_sentimientos.security.auth.dto.AuthResponseDto;
import com.sistemalocal.baul_de_los_sentimientos.security.auth.dto.LoginRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.security.configurations.exceptions.ErrorResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

public interface AuthApi {

        @Operation(
    tags = { "autenticacion" },
    summary = "Iniciar sesion",
    description = "Permite a un usuario iniciar sesión proporcionando su nombre de usuario y contraseña.",
    responses = {
        @ApiResponse(
            responseCode = "200",
            description = "Inicio de sesión exitoso. Retorna un token.",
            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = AuthResponseDto.class))
        ),
        @ApiResponse(
            responseCode = "401", 
            description = "Credenciales inválidas (usuario o contraseña incorrectos.)",
            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Usuario inactivo o bloqueado.",
            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor.",
            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ErrorResponse.class))
        )
    }
)
@PostMapping(value = "/iniciar-sesion", produces = MediaType.APPLICATION_JSON_VALUE)
ResponseEntity<AuthResponseDto> iniciarSesion(@RequestBody LoginRequestDto loginRequestDto);

}
