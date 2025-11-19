package com.sistemalocal.baul_de_los_sentimientos.compras.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.ProveedorRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.ProveedorResponseDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

public interface ProveedorApi {

    // CREAR PROVEEDOR
    // -----------------

    @Operation(
    tags = { "Proveedores" },
    summary = "Registrar un nuevo proveedor",
    description = "Registra un nuevo proveedor en el sistema.",
    responses = {
    
        @ApiResponse(
            responseCode = "201", 
            description = "proveedor registrado exitosamente",
            content = @Content(schema = @Schema(implementation = ProveedorResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400", 
            description = "Datos de entrada inválidos"
        ),
        @ApiResponse(
            responseCode = "500", 
            description = "Error interno del servidor"
        )
    }
    
)   @PostMapping("/registrar-proveedor")
    ResponseEntity<ProveedorResponseDTO> createProveedor(@RequestBody @Valid ProveedorRequestDTO requestDTO);

    // LISTAR PROVEEDORES
    // -----------------

     @Operation(
        tags = {"Proveedores" },
        summary = "Listar todos los proveedores", 
        description = "Permite listar todos los proveedores registrados en el sistema.",
        responses = {

            @ApiResponse(responseCode = "200",
             description = "Lista de usuarios obtenida exitosamente.",
             content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
              schema = @Schema(implementation = ProveedorResponseDTO.class))
            ),
            @ApiResponse(
                responseCode = "403",
                description = "No tienes permisos para ver la lista de usuarios."
            )
        }
    )
   
    @GetMapping(value = "/listar-proveedores", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<List<ProveedorResponseDTO>> getAllUsuarios();

    // PROVEEDOR POR ID
    // -----------------

        @Operation(
        tags = { "Proveedores" },
        summary = "Obtener proveedor por ID",
        description = "Devuelve la información de un proveedor según su ID.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Proveedor encontrado exitosamente",
                content = @Content(schema = @Schema(implementation = ProveedorResponseDTO.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Proveedor no encontrado"
            )
        }
    )
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ProveedorResponseDTO> getProveedorById(@PathVariable("id") int id);

    // ACTUALIZAR PROVEEDOR
    // -----------------
    @Operation(
        tags = { "Proveedores" },
        summary = "Actualizar un proveedor",
        description = "Permite actualizar la información de un proveedor existente.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Proveedor actualizado exitosamente",
                content = @Content(schema = @Schema(implementation = ProveedorResponseDTO.class))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Datos inválidos"
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Proveedor no encontrado"
            )
        }
    )
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ProveedorResponseDTO> updateProveedor(
            @PathVariable("id")int id,
            @RequestBody ProveedorRequestDTO requestDTO);

    // ELIMINAR PROVEEDOR
    // -----------------        

    @Operation(
        tags = { "Proveedores" },
        summary = "Eliminar un proveedor",
        description = "Elimina un proveedor solo si no tiene compras asociadas.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Proveedor eliminado exitosamente",
                content = @Content(schema = @Schema(implementation = ProveedorResponseDTO.class))
            ),
            @ApiResponse(
                responseCode = "400",
                description = "El proveedor tiene compras asociadas. Solo se puede desactivar."
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Proveedor no encontrado"
            )
        }
    )
    @DeleteMapping("/{id}")
    ResponseEntity<ProveedorResponseDTO> deleteProveedor(@PathVariable("id") int id);

    // DESACTIVAR PROVEEDOR
    // -----------------
    @Operation(
        tags = { "Proveedores" },
        summary = "Desactivar proveedor",
        description = "Marca un proveedor como inactivo sin eliminarlo.",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Proveedor desactivado exitosamente",
                content = @Content(schema = @Schema(implementation = ProveedorResponseDTO.class))
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Proveedor no encontrado"
            )
        }
    )
    @PutMapping("/{id}/desactivar")
    ResponseEntity<ProveedorResponseDTO> disableProveedor(@PathVariable("id") int id);

}


