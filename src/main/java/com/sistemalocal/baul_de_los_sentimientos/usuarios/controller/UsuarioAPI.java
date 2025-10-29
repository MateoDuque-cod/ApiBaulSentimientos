package com.sistemalocal.baul_de_los_sentimientos.usuarios.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.ActualizarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.LoginDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.RegistrarUsuarioDto;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;

public interface UsuarioAPI {

    @Operation(

        tags = { "Usuarios" },
        summary = "Iniciar sesion",
        description = "Permite a un usuario iniciar sesion proporcionando su nombre de usuario y contraseña.",
        responses = {

                @ApiResponse(
                    responseCode = "200",
                    description = "Inicio de sesion exitoso.",
                    content = {
                        @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                 schema = @Schema(implementation = Usuario.class)
                        )
                    }
                ),

                @ApiResponse(
                    responseCode = "400",
                    description = "Datos de entrada incorrectos o incompletos"
                ),
                
                @ApiResponse(
                    responseCode = "401",
                    description = " Usuario o contraseña no coinciden."
                ),

                @ApiResponse(
                    responseCode = "403",
                    description = "Usuario inactivo o sin permisos."
                )
            }
        )

    @PostMapping(value = "/iniciar-sesion", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<Usuario> iniciarSesion(@RequestBody LoginDto loginDto);

    @Operation(
        tags = {"Usuarios"},
        summary = "Registrar Usuario Nuevo.",
        description = "Permite registrar un nuevo usuario en el sistema.\n" +
                      "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.",
        responses ={

            @ApiResponse(
                responseCode = "201: " + "Creado",
                description = "Usuario creado exitosamente.",
                content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                             schema = @Schema(implementation = Usuario.class))
                }
            ),

            @ApiResponse(
                responseCode = "400: " + "Datos invalidos.",
                description = "datos invalidos o el usuario ya existe."
            ),

            @ApiResponse(
                responseCode = "403: " + "sin permisos.",
                description = "No tiene permisos para registrar usuarios."
            )
        }
    )

    @PostMapping(value = "/registrar", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<Usuario> registrarUsuario(@RequestBody RegistrarUsuarioDto registrarDto, @RequestHeader("usuario-id") int idUsuarioLogueado);

    @Operation(
        tags = {"Usuarios"},
        summary = "Buscar por id.",
        description = "Buscar un usuario por el id.",

        responses = {

            @ApiResponse(
                responseCode = "200",
                description = "Usuario encontrado exitosamente.",
                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                   schema = @Schema(implementation = Usuario.class))
            ),

            @ApiResponse(
                responseCode = "400",
                description = "id de usuario invalido."
            ),

            @ApiResponse(
                responseCode = "403",
                description = "No tienes permisos para buscar usuarios."

            ),

            @ApiResponse(
                responseCode = "404",
                description = "id no encontrado."
            )

        }
    )

    @GetMapping(value = "/buscar/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<Usuario> buscarUsuarioPorId(@PathVariable int id, @RequestHeader("usuario-id") int idUsuarioLogueado);

    @Operation(
        tags = {"usuarios"},
        summary = "Actualizar usuarios.",
        description = "Permite actualizar los datos de usuarios existentes\n"+
                      "Solo los usuarios con rol ADMIN pueden actualizar usuarios.",
        responses = {

            @ApiResponse(
                responseCode = "200",
                description = "Usuario actualizado correctamente."
            ),

            @ApiResponse(
                responseCode = "400",
                description = "Los datos registrados no son validos o el usuario ya existe."
            ),

            @ApiResponse(
                responseCode = "403",
                description = "No tiene permisos para actualizar usuarios."
            ),

            @ApiResponse(
                responseCode = "404",
                description = "no se ha encontrado el usuario a actualizar."
            )
        }
    )

    @PostMapping(value = "/actualizar/{id}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<Usuario> actualizarUsuario(@PathVariable int id, @RequestBody ActualizarUsuarioDto actualizarDto, @RequestHeader("usuario-id") int idUsuarioLogueado);

    @Operation(
        tags = {"Usuarios"},
        summary = "Cambiar estado.",
        description = "Permite cambiar el estado del usuario activado/desactivado.\n"+
                      "Solo los usuarios con rol ADMIN pueden actualizar usuarios.",
        responses = {

            @ApiResponse(
                responseCode = "200",
                description = "El estado ha sido actualizado correctamente.",
                content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = Usuario.class))
                }
            ),

            @ApiResponse(
                responseCode = "403",
                description = "No tienes permisos para cambiar estados."
            ),

            @ApiResponse(
                responseCode = "404",
                description = "no se ha encontrado el usuario a actualizar."
            )
        } 
    )

    @PatchMapping(value = "/{id}/estado", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<Usuario>cambiarEstadoUsuario(@PathVariable int id, @RequestParam boolean activo, @RequestHeader ("usuario-id") int idUsuarioLogueado);

    @Operation(

        tags = { "Usuarios" },
        summary = "Listar todos los usuarios",
        description = "Permite listar todos los usuarios registrados en el sistema.\n" +
                      "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.",
        responses = {

                @ApiResponse(
                    responseCode = "200",
                    description = "Lista de usuarios obtenida exitosamente.",
                    content = {
                        @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                 schema = @Schema(implementation = Usuario.class)
                        )
                    }
                ),

                @ApiResponse(
                    responseCode = "403",
                    description = "No tienes permisos para ver la lista de usuarios."
                )
            }
    )

    @GetMapping(value = "/listar-usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<List<Usuario>> getAllUsuarios(@RequestHeader("usuario-id") int idUsuarioLogueado);
}
