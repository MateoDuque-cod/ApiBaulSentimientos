package com.sistemalocal.baul_de_los_sentimientos.inventario.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ComponeDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ProductoRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ProductoResponseDTO;

import java.util.List;

public interface ProductoApi {

    @Operation(tags = {"Inventario - Productos"}, 
               summary = "Registrar producto", 
               description = "Registra un nuevo producto en el sistema con sus categorías asociadas.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", 
                    description = "Producto creado exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, 
                                       schema = @Schema(implementation = ProductoResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "Datos de producto inválidos"),
        @ApiResponse(responseCode = "409", 
                    description = "Ya existe un producto con ese nombre"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para registrar productos"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PostMapping(value = "/crear-producto", 
                 produces = MediaType.APPLICATION_JSON_VALUE, 
                 consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ProductoResponseDTO> createProducto(@RequestBody ProductoRequestDTO requestDTO);

    @Operation(tags = {"Inventario - Productos"}, 
               summary = "Listar productos", 
               description = "Obtiene todos los productos registrados en el sistema con sus categorías y stock actual.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Lista de productos obtenida exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = ProductoResponseDTO.class))),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para ver los productos"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/lista-productos", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<List<ProductoResponseDTO>> getAllProductos();

    @Operation(tags = {"Inventario - Productos"}, 
               summary = "Buscar producto por ID", 
               description = "Busca y retorna un producto específico por su ID incluyendo todas sus categorías.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Producto encontrado exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = ProductoResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "ID de producto inválido"),
        @ApiResponse(responseCode = "404", 
                    description = "Producto no encontrado"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para buscar productos"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/buscar-producto/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ProductoResponseDTO> getProductoById(@PathVariable("id") Integer id);

    @Operation(tags = {"Inventario - Productos"}, 
               summary = "Actualizar producto", 
               description = "Actualiza la información de un producto existente.\n" +
                            "Si se modifica el margen de ganancia, se recalcula automáticamente el precio de venta.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Producto actualizado exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = ProductoResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "Datos de producto inválidos"),
        @ApiResponse(responseCode = "404", 
                    description = "Producto no encontrado"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para actualizar productos"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PutMapping(value = "/actualizar-producto/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE, 
                consumes = MediaType.APPLICATION_JSON_VALUE)
                
    ResponseEntity<ProductoResponseDTO> updateProducto(@PathVariable("id") Integer id, 
    @RequestBody ProductoRequestDTO requestDTO);

    @Operation(tags = {"Inventario - Productos"}, 
               summary = "Desactivar producto", 
               description = "Desactiva un producto existente en el sistema.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Producto desactivado exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = ProductoResponseDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "ID de producto inválido"),
        @ApiResponse(responseCode = "404", 
                    description = "Producto no encontrado"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para desactivar productos"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PutMapping(value = "/desactivar-producto/{id}", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ProductoResponseDTO> disableProducto(@PathVariable("id") Integer id);

    
    
    //################# ENDPOINTS PARA LOS COMBOS ###############################



        @Operation(tags = {"Inventario - Productos"}, 
               summary = "Agregar componente a combo", 
               description = "Agrega un producto como componente de un combo.\n" +
                            "El precio del combo se recalcula automáticamente.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", 
                    description = "Componente agregado exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, 
                                       schema = @Schema(implementation = ComponeDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "Datos de componente inválidos"),
        @ApiResponse(responseCode = "404", 
                    description = "Combo o producto no encontrado"),
        @ApiResponse(responseCode = "409", 
                    description = "El producto ya está en el combo"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para gestionar combos"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PostMapping(value = "/{comboId}/agregar-componente", 
                 produces = MediaType.APPLICATION_JSON_VALUE, 
                 consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ComponeDTO> agregarComponente(@PathVariable("comboId") Integer comboId, 
    @RequestBody ComponeDTO requestDTO);

    @Operation(tags = {"Inventario - Productos"}, 
               summary = "Listar componentes de combo", 
               description = "Obtiene todos los productos que componen un combo específico.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Lista de componentes obtenida exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = ComponeDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "ID de combo inválido"),
        @ApiResponse(responseCode = "404", 
                    description = "Combo no encontrado"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para ver componentes"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @GetMapping(value = "/{comboId}/componentes", 
                produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<List<ComponeDTO>> getComponentes(@PathVariable("comboId") Integer comboId);

    @Operation(tags = {"Inventario - Productos"}, 
               summary = "Eliminar componente de combo", 
               description = "Elimina un producto de los componentes de un combo.\n" +
                            "El precio del combo se recalcula automáticamente.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", 
                    description = "Componente eliminado exitosamente"),
        @ApiResponse(responseCode = "400", 
                    description = "IDs inválidos"),
        @ApiResponse(responseCode = "404", 
                    description = "Combo, producto o relación no encontrada"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para eliminar componentes"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @DeleteMapping(value = "/{comboId}/eliminar-componente/{productoId}")
    ResponseEntity<Void> eliminarComponente(@PathVariable("comboId") Integer comboId, 
     @PathVariable("productoId") Integer productoId);

    @Operation(tags = {"Inventario - Productos"}, 
               summary = "Actualizar cantidad de componente", 
               description = "Actualiza la cantidad de un producto en un combo.\n" +
                            "El precio del combo se recalcula automáticamente.\n" +
                            "Solo los usuarios con rol ADMIN pueden acceder a esta funcionalidad.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", 
                    description = "Cantidad actualizada exitosamente",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                       schema = @Schema(implementation = ComponeDTO.class))),
        @ApiResponse(responseCode = "400", 
                    description = "Datos inválidos"),
        @ApiResponse(responseCode = "404", 
                    description = "Combo, producto o relación no encontrada"),
        @ApiResponse(responseCode = "403", 
                    description = "No tiene permisos para actualizar componentes"),
        @ApiResponse(responseCode = "500", 
                    description = "Error interno del servidor")
    })
    @PutMapping(value = "/{comboId}/actualizar-cantidad/{productoId}", 
                produces = MediaType.APPLICATION_JSON_VALUE, 
                consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ComponeDTO> actualizarCantidadComponente(@PathVariable("comboId") Integer comboId,
    @PathVariable("productoId") Integer productoId,@RequestBody Integer nuevaCantidad);

}