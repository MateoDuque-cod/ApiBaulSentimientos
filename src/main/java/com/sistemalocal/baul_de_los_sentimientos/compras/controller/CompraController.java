package com.sistemalocal.baul_de_los_sentimientos.compras.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.service.CompraService;

@RestController
@RequestMapping("/compras")
@PreAuthorize("hasRole('ADMIN')")
public class CompraController implements CompraApi {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @Override
    public ResponseEntity<CompraResponseDTO> createCompra(@RequestBody CompraRequestDto compraRequest) {
        CompraResponseDTO response = compraService.createCompra(compraRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<List<CompraResponseDTO>> getAllCompras() {
        List<CompraResponseDTO> compras = compraService.getAll();
        return ResponseEntity.ok(compras);
    }

    @Override
    public ResponseEntity<CompraResponseDTO> getCompraById(@PathVariable("id") Integer id) {
        return compraService.getCompraById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<CompraResponseDTO> cancelarCompra(@PathVariable("id") Integer id) {
        CompraResponseDTO response = compraService.cancelarCompra(id);
        return ResponseEntity.ok(response);
    }
}