package com.sistemalocal.baul_de_los_sentimientos.compras.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraResponseDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.service.CompraService;


@RestController
@RequestMapping("/api/compras")
@PreAuthorize("hasRole('ADMIN')")
public class CompraController implements CompraApi{

    private final CompraService compraService;

    public CompraController(CompraService compraService){
        this.compraService = compraService;
    }

    @Override
    public ResponseEntity<CompraResponseDto> registrarCompra(CompraRequestDto compraRequest) {

    CompraResponseDto response = compraService.registrarCompra(compraRequest);

        return ResponseEntity.ok(response);
    }

}
