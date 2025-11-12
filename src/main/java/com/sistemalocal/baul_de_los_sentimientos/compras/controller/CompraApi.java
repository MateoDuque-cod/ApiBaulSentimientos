package com.sistemalocal.baul_de_los_sentimientos.compras.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraResponseDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

public interface CompraApi {

    @Operation(
    tags = { "Compras" },
    summary = "Registrar una nueva compra",
    description = "Registra una compra a un proveedor y actualiza el stock de productos automaticamente.",
    responses = {
    
        @ApiResponse(
            responseCode = "200", 
            description = "Compra registrada exitosamente",
            content = @Content(schema = @Schema(implementation = CompraResponseDto.class))
        ),
        @ApiResponse(
            responseCode = "400", 
            description = "Datos de entrada inválidos"
        ),
        @ApiResponse(
            responseCode = "404", 
            description = "Proveedor o producto no encontrado"
        ),
        @ApiResponse(
            responseCode = "500", 
            description = "Error interno del servidor"
        )
    }
    
)   @PostMapping("/registrar-compra")
    ResponseEntity<CompraResponseDto> registrarCompra(@RequestBody CompraRequestDto compraRequest);

}
