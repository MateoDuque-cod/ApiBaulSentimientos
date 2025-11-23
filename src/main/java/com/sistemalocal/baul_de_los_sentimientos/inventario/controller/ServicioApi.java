package com.sistemalocal.baul_de_los_sentimientos.inventario.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ServicioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ServicioResponseDTO;

import java.util.List;

public interface ServicioApi {

    @Operation(tags = {"Servicios"}, 
               summary = "Registrar servicio", 
               description = "Registra un nuevo servicio en el sistema (empacar, decorar, etc.).\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", 
                    description = "Servicio creado exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, 
                                       schema = @Schema(implementation = ServicioResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "Datos de servicio inválidos"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para registrar servicios"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PostMapping(value = "/crear-servicio", 
                 produces = MediaType.APPLICATION_JSON_VALUE, 
                 consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ServicioResponseDTO> createServicio(@RequestBody ServicioRequestDTO requestDTO);

    @Operation(tags = {"Servicios"}, 
               summary = "Listar servicios", 
               description = "Obtiene todos los servicios registrados en el sistema.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Lista de servicios obtenida exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = ServicioResponseDTO.class))),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para ver los servicios"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/lista-servicios", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<List<ServicioResponseDTO>> getAllServicios();

    @Operation(tags = {"Servicios"}, 
               summary = "Buscar servicio por ID", 
               description = "Busca y retorna un servicio específico por su ID.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Servicio encontrado exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = ServicioResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "ID de servicio inválido"),
        @ApiResponse(responseCode = "404", 
                    description = "Servicio no encontrado"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para buscar servicios"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/buscar-servicio/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ServicioResponseDTO> getServicioById(@PathVariable("id") Integer id);

    @Operation(tags = {"Servicios"}, 
               summary = "Actualizar servicio", 
               description = "Actualiza la información de un servicio existente.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Servicio actualizado exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = ServicioResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "Datos de servicio inválidos"),
        @ApiResponse(responseCode = "404", 
                    description = "Servicio no encontrado"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para actualizar servicios"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PutMapping(value = "/actualizar-servicio/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE, 
                consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ServicioResponseDTO> updateServicio(@PathVariable("id") Integer id, 
    @RequestBody ServicioRequestDTO requestDTO);

    @Operation(tags = {"Servicios"}, 
               summary = "Desactivar servicio", 
               description = "Desactiva un servicio existente en el sistema.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Servicio desactivado exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = ServicioResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "ID de servicio inválido"),
        @ApiResponse(responseCode = "404", 
                    description = "Servicio no encontrado"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para desactivar servicios"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PutMapping(value = "/desactivar-servicio/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ServicioResponseDTO> disableServicio(@PathVariable("id") Integer id);
}