package com.sistemalocal.baul_de_los_sentimientos.inventario.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ServicioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ServicioResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.service.ServicioService;

@RestController
@RequestMapping("/servicios")
@PreAuthorize("hasRole('ADMIN')")
public class ServicioController implements ServicioApi {

    private final ServicioService servicioService;

    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    @Override
    public ResponseEntity<ServicioResponseDTO> createServicio(@RequestBody ServicioRequestDTO requestDTO) {
        ServicioResponseDTO response = servicioService.createServicio(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<List<ServicioResponseDTO>> getAllServicios() {
        List<ServicioResponseDTO> servicios = servicioService.getAll();
        return ResponseEntity.ok(servicios);
    }

    @Override
    public ResponseEntity<ServicioResponseDTO> getServicioById(@PathVariable("id") Integer id) {
        return servicioService.getById(id).map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<ServicioResponseDTO> updateServicio(@PathVariable("id") Integer id, 
        @RequestBody ServicioRequestDTO requestDTO) {
        ServicioResponseDTO response = servicioService.updateServicio(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ServicioResponseDTO> disableServicio(@PathVariable("id") Integer id) {
        ServicioResponseDTO response = servicioService.disableServicio(id);
        return ResponseEntity.ok(response);
    }
}