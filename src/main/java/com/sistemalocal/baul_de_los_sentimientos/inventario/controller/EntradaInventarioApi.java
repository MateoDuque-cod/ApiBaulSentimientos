package com.sistemalocal.baul_de_los_sentimientos.inventario.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioResponseDTO;

import java.util.List;

public interface EntradaInventarioApi {

    @Operation(tags = {"Inventario - Entradas"}, 
               summary = "Registrar entrada de inventario", 
               description = "Registra una nueva entrada de inventario y actualiza stock automáticamente. " +
                            "Si es mediante compra el ingreso es automático, " +
                            "si es por otro motivo como (devoluciones, ajustes, etc.) se realiza manual.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", 
            description = "Entrada creada exitosamente",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE, 
            schema = @Schema(implementation = EntradaInventarioResponseDTO.class)
            )
        ),
        @ApiResponse(responseCode = "400", 
                    description = "Datos de entrada inválidos"),

        @ApiResponse(responseCode = "404", 
                    description = "Producto, usuario o detalle de compra no encontrado"),

        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para registrar entradas"),
                    
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PostMapping(value = "/registrar-entrada",produces = MediaType.APPLICATION_JSON_VALUE, 
    consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<EntradaInventarioResponseDTO> createEntrada(@RequestBody EntradaInventarioRequestDTO requestDTO);

    @Operation(tags = {"Inventario - Entradas"}, 
               summary = "Listar todas las entradas", 
               description = "Obtiene la lista completa de entradas de inventario registradas en el sistema.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Lista de entradas obtenida exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = EntradaInventarioResponseDTO.class))),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para ver las entradas"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/listar-entradas",produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<List<EntradaInventarioResponseDTO>> getAllEntradas();

    @Operation(tags = {"Inventario - Entradas"}, 
               summary = "Buscar entrada por ID", 
               description = "Busca y retorna una entrada de inventario específica según su ID.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Entrada encontrada exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = EntradaInventarioResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "ID de entrada inválido"),
        @ApiResponse(responseCode = "404", 
                    description = "Entrada no encontrada"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para buscar entradas"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/buscar/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<EntradaInventarioResponseDTO> getEntradaById(@PathVariable("id") Integer id);

    @Operation(tags = {"Inventario - Entradas"}, 
               summary = "Actualizar entrada de inventario", 
               description = "Actualiza los datos de una entrada de inventario existente.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Entrada actualizada exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = EntradaInventarioResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", 
                    description = "Entrada no encontrada"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para actualizar entradas"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })

    @PutMapping(value = "/actualizar/{id}",produces = MediaType.APPLICATION_JSON_VALUE, 
    consumes = MediaType.APPLICATION_JSON_VALUE)           
    ResponseEntity<EntradaInventarioResponseDTO> updateEntrada(@PathVariable("id") Integer id,
    @RequestBody EntradaInventarioRequestDTO requestDTO);
}