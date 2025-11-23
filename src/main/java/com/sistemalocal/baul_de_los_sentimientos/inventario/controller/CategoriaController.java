package com.sistemalocal.baul_de_los_sentimientos.inventario.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.CategoriaRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.CategoriaResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.service.CategoriaService;

@RestController
@RequestMapping("/inventario-categorias")
@PreAuthorize("hasRole('ADMIN')")
public class CategoriaController implements CategoriaApi {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @Override
    public ResponseEntity<CategoriaResponseDTO> createCategoria(@RequestBody CategoriaRequestDTO requestDTO) {
        CategoriaResponseDTO response = categoriaService.createCategoria(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<List<CategoriaResponseDTO>> getAllCategorias() {
        List<CategoriaResponseDTO> categorias = categoriaService.getAll();
        return ResponseEntity.ok(categorias);
    }

    @Override
    public ResponseEntity<CategoriaResponseDTO> getCategoriaById(@PathVariable("id") Integer id) {
        return categoriaService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<CategoriaResponseDTO> updateCategoria(@PathVariable("id") Integer id, 
        @RequestBody CategoriaRequestDTO requestDTO) {
        CategoriaResponseDTO response = categoriaService.updateCategoria(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<CategoriaResponseDTO> disableCategoria(@PathVariable("id") Integer id) {
        CategoriaResponseDTO response = categoriaService.disableCategoria(id);
        return ResponseEntity.ok(response);
    }
}
