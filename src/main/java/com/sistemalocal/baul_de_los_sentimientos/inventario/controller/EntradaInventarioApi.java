package com.sistemalocal.baul_de_los_sentimientos.inventario.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioResponseDTO;

import java.util.List;

@Tag(name = "Inventario - Entradas", description = "API para gestión de entradas de inventario")
@RequestMapping("/api/inventario/entradas")
public interface EntradaInventarioApi {

    @Operation(
        summary = "Crear una entrada",
        description = "Registra una nueva entrada de inventario y actualiza stock. " +
                     "Si es mediante compra el ingreso es automático, " +
                     "si es por otro motivo como (devoluciones, ajustes, etc.) se realiza manual."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201", 
            description = "Entrada creada exitosamente",
            content = @Content(schema = @Schema(implementation = EntradaInventarioResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400", 
            description = "Datos de entrada inválidos"
        ),
        @ApiResponse(
            responseCode = "404", 
            description = "Producto, usuario o detalle de compra no encontrado"
        ),
        @ApiResponse(
            responseCode = "500", 
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/registrar-entrada")
    ResponseEntity<EntradaInventarioResponseDTO> createEntrada(
        @RequestBody EntradaInventarioRequestDTO requestDTO);

    @Operation(
        summary = "Obtener todas las entradas",
        description = "lista completa de entradas de inventario registradas"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200", 
            description = "Lista de entradas obtenida exitosamente",
            content = @Content(schema = @Schema(implementation = EntradaInventarioResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "500", 
            description = "Error interno del servidor"
        )
    })

    @GetMapping("/listarEntradas")
    ResponseEntity<List<EntradaInventarioResponseDTO>> getAllEntradas();

    @Operation(
        summary = "Obtener entrada por ID",
        description = "Retorna una entrada de inventario segun el ID"
    )

    @ApiResponses({
        @ApiResponse(
            responseCode = "200", 
            description = "Entrada encontrada exitosamente",
            content = @Content(schema = @Schema(implementation = EntradaInventarioResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404", 
            description = "Entrada no encontrada"
        ),
        @ApiResponse(
            responseCode = "500", 
            description = "Error interno del servidor"
        )
    })
    @GetMapping("/buscar/{id}")
    ResponseEntity<EntradaInventarioResponseDTO> getEntradaById(@PathVariable("id") Integer id);

    @Operation(
        summary = "Actualizar una entrada",
        description = "Actualiza los datos de una entrada de inventario."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200", 
            description = "Entrada actualizada exitosamente",
            content = @Content(schema = @Schema(implementation = EntradaInventarioResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400", 
            description = "Datos de entrada inválidos"
        ),
        @ApiResponse(
            responseCode = "404", 
            description = "Entrada no encontrada"
        ),
        @ApiResponse(
            responseCode = "500", 
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar/{id}")
    ResponseEntity<EntradaInventarioResponseDTO> updateEntrada(
            @PathVariable("id") Integer id, 
            @RequestBody EntradaInventarioRequestDTO requestDTO);
}