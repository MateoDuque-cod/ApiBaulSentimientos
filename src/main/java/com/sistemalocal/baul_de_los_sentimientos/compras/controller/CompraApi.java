package com.sistemalocal.baul_de_los_sentimientos.compras.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraResponseDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

public interface CompraApi {

    @Operation(tags = {"Compras"}, 
               summary = "Registrar compra", 
               description = "Registra una nueva compra a un proveedor y genera entradas de inventario automáticamente.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", 
                    description = "Compra registrada exitosamente",
                    content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE, 
                    schema = @Schema(implementation = CompraResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "Datos de compra inválidos"),
        @ApiResponse(responseCode = "404", 
                    description = "Proveedor o producto no encontrado"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para registrar compras"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PostMapping(value = "/registrar-compra",produces = MediaType.APPLICATION_JSON_VALUE, 
    consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CompraResponseDTO> createCompra(@RequestBody CompraRequestDto compraRequest);

    @Operation(tags = {"Compras"}, 
               summary = "Listar compras", 
               description = "Obtiene todas las compras registradas en el sistema.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Lista de compras obtenida exitosamente",
                    content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = CompraResponseDTO.class))),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para ver las compras"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/lista-compras", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<List<CompraResponseDTO>> getAllCompras();

    @Operation(tags = {"Compras"}, 
               summary = "Buscar compra por ID", 
               description = "Busca y retorna una compra específica por su ID.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Compra encontrada exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = CompraResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "ID de compra inválido"),
        @ApiResponse(responseCode = "404", 
                    description = "Compra no encontrada"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para buscar compras"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/buscar-compra/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CompraResponseDTO> getCompraById(@PathVariable("id") Integer id);

    @Operation(tags = {"Compras"}, 
               summary = "Cancelar compra", 
               description = "Cancela una compra existente y revierte el stock en inventario.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Compra cancelada exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = CompraResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "ID de compra inválido"),
        @ApiResponse(responseCode = "404", 
                    description = "Compra no encontrada"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para cancelar compras"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PutMapping(value = "/cancelar-compra/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CompraResponseDTO> cancelarCompra(@PathVariable("id") Integer id);
}