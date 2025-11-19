package com.sistemalocal.baul_de_los_sentimientos.compras.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.ProveedorRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.ProveedorResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.service.ProveedorService;

@RestController
@RequestMapping("/proveedores")
@PreAuthorize("hasRole('ADMIN')")
public class ProveedorController implements ProveedorApi {

    private final ProveedorService proveedorService;

    public ProveedorController(ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }

    @Override
    public ResponseEntity<ProveedorResponseDTO> createProveedor(ProveedorRequestDTO requestDTO) {

        ProveedorResponseDTO save = proveedorService.createProveedor(requestDTO);
        return ResponseEntity.status(201).body(save);
    }

    @Override
    public ResponseEntity<List<ProveedorResponseDTO>> getAllUsuarios() {

        List<ProveedorResponseDTO> proveedores = proveedorService.getAll();
        return ResponseEntity.ok(proveedores);

    }

    @Override
    public ResponseEntity<ProveedorResponseDTO> getProveedorById(int id) {

        return proveedorService.getProveedorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<ProveedorResponseDTO> updateProveedor(int id, ProveedorRequestDTO requestDTO) {

        ProveedorResponseDTO updated = proveedorService.updateProveedor(id, requestDTO);

        return ResponseEntity.ok(updated);
    }

    @Override
    public ResponseEntity<ProveedorResponseDTO> deleteProveedor(int id) {

        ProveedorResponseDTO deleted = proveedorService.deleteProveedor(id);

        return ResponseEntity.ok(deleted);

    }

    @Override
    public ResponseEntity<ProveedorResponseDTO> disableProveedor(int id) {
    
        ProveedorResponseDTO disabled = proveedorService.disableProveedor(id);

        return ResponseEntity.ok(disabled);
    }

}
