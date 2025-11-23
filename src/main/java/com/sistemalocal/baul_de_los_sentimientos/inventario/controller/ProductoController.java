package com.sistemalocal.baul_de_los_sentimientos.inventario.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ComponeDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ProductoRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ProductoResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.service.ProductoComponeService;
import com.sistemalocal.baul_de_los_sentimientos.inventario.service.ProductoService;

@RestController
@RequestMapping("/inventario-productos")
@PreAuthorize("hasRole('ADMIN')")
public class ProductoController implements ProductoApi {

    private final ProductoService productoService;
    private final ProductoComponeService productoComponeService;

    public ProductoController(ProductoService productoService,
            ProductoComponeService productoComponeService) {
        this.productoService = productoService;
        this.productoComponeService = productoComponeService;
    }

    @Override
    public ResponseEntity<ProductoResponseDTO> createProducto(@RequestBody ProductoRequestDTO requestDTO) {
        ProductoResponseDTO response = productoService.createProducto(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<List<ProductoResponseDTO>> getAllProductos() {
        List<ProductoResponseDTO> productos = productoService.getAll();
        return ResponseEntity.ok(productos);
    }

    @Override
    public ResponseEntity<ProductoResponseDTO> getProductoById(@PathVariable("id") Integer id) {
        return productoService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<ProductoResponseDTO> updateProducto(@PathVariable("id") Integer id,
            @RequestBody ProductoRequestDTO requestDTO) {
        ProductoResponseDTO response = productoService.updateProducto(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ProductoResponseDTO> disableProducto(@PathVariable("id") Integer id) {
        ProductoResponseDTO response = productoService.disableProducto(id);
        return ResponseEntity.ok(response);
    }

    
    @PostMapping("/{comboId}/agregar-componente")
    public ResponseEntity<ComponeDTO> agregarComponente(@PathVariable("comboId") Integer comboId,
            @RequestBody ComponeDTO requestDTO) {
        ComponeDTO response = productoComponeService.createProductoCombo(comboId, requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{comboId}/componentes")
    public ResponseEntity<List<ComponeDTO>> getComponentes(@PathVariable("comboId") Integer comboId) {
        List<ComponeDTO> componentes = productoComponeService.getProductosDelCombo(comboId);
        return ResponseEntity.ok(componentes);
    }

    @DeleteMapping("/{comboId}/eliminar-componente/{productoId}")
    public ResponseEntity<Void> eliminarComponente(@PathVariable("comboId") Integer comboId,
            @PathVariable("productoId") Integer productoId) {
        productoComponeService.deleteProductoDeCombo(comboId, productoId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{comboId}/actualizar-cantidad/{productoId}")
    public ResponseEntity<ComponeDTO> actualizarCantidadComponente(@PathVariable("comboId") Integer comboId,
            @PathVariable("productoId") Integer productoId,
            @RequestBody Integer nuevaCantidad) {
        ComponeDTO response = productoComponeService.updateProductoDeCombo(comboId, productoId, nuevaCantidad);
        return ResponseEntity.ok(response);
    }
}
