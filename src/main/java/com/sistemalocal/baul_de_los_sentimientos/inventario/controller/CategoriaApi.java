package com.sistemalocal.baul_de_los_sentimientos.inventario.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.CategoriaRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.CategoriaResponseDTO;

import java.util.List;

public interface CategoriaApi {

    @Operation(tags = {"Inventario - Categorías"}, 
               summary = "Registrar categoría", 
               description = "Registra una nueva categoría de productos en el sistema.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", 
                    description = "Categoría creada exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, 
                    schema = @Schema(implementation = CategoriaResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "Datos de categoría inválidos"),
        @ApiResponse(responseCode = "409", 
                    description = "Ya existe una categoría con ese nombre"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para registrar categorías"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PostMapping(value = "/crear-categoria",produces = MediaType.APPLICATION_JSON_VALUE, 
    consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CategoriaResponseDTO> createCategoria(@RequestBody CategoriaRequestDTO requestDTO);

    @Operation(tags = {"Inventario - Categorías"}, 
               summary = "Listar categorías", 
               description = "Obtiene todas las categorías registradas en el sistema.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Lista de categorías obtenida exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = CategoriaResponseDTO.class))),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para ver las categorías"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/lista-categorias",produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<List<CategoriaResponseDTO>> getAllCategorias();

    @Operation(tags = {"Inventario - Categorías"}, 
               summary = "Buscar categoría por ID", 
               description = "Busca y retorna una categoría específica por su ID.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Categoría encontrada exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = CategoriaResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "ID de categoría inválido"),
        @ApiResponse(responseCode = "404", 
                    description = "Categoría no encontrada"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para buscar categorías"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/buscar-categoria/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CategoriaResponseDTO> getCategoriaById(@PathVariable("id") Integer id);

    @Operation(tags = {"Inventario - Categorías"}, 
               summary = "Actualizar categoría", 
               description = "Actualiza la información de una categoría existente.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Categoría actualizada exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = CategoriaResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "Datos de categoría inválidos"),
        @ApiResponse(responseCode = "404", 
                    description = "Categoría no encontrada"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para actualizar categorías"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PutMapping(value = "/actualizar-categoria/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE, 
                consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CategoriaResponseDTO> updateCategoria(@PathVariable("id") Integer id, 
    @RequestBody CategoriaRequestDTO requestDTO);

    @Operation(tags = {"Inventario - Categorías"}, 
               summary = "Desactivar categoría", 
               description = "Desactiva una categoría existente en el sistema.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Categoría desactivada exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = CategoriaResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "ID de categoría inválido"),
        @ApiResponse(responseCode = "404", 
                    description = "Categoría no encontrada"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para desactivar categorías"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PutMapping(value = "/desactivar-categoria/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CategoriaResponseDTO> disableCategoria(@PathVariable("id") Integer id);
}