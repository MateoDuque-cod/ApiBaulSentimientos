package com.sistemalocal.baul_de_los_sentimientos.inventario.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.service.EntradaInventarioService;

@RestController
@RequestMapping("/inventario-entradas")
@PreAuthorize("hasRole('ADMIN')")
public class EntradaInventarioController implements EntradaInventarioApi {

    private final EntradaInventarioService entradaInventarioService;

    public EntradaInventarioController(EntradaInventarioService entradaInventarioService) {
        this.entradaInventarioService = entradaInventarioService;
    }

    @Override
    public ResponseEntity<EntradaInventarioResponseDTO> createEntrada(@RequestBody EntradaInventarioRequestDTO requestDTO) {
        EntradaInventarioResponseDTO response = entradaInventarioService.createEntrada(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<List<EntradaInventarioResponseDTO>> getAllEntradas() {
        List<EntradaInventarioResponseDTO> entradas = entradaInventarioService.getAll();
        return ResponseEntity.ok(entradas);
    }

    @Override
    public ResponseEntity<EntradaInventarioResponseDTO> getEntradaById(@PathVariable("id") Integer id) {
        return entradaInventarioService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<EntradaInventarioResponseDTO> updateEntrada(@PathVariable("id") Integer id, 
                                                                      @RequestBody EntradaInventarioRequestDTO requestDTO) {
        EntradaInventarioResponseDTO response = entradaInventarioService.updateEntrada(id, requestDTO);
        return ResponseEntity.ok(response);
    }
}