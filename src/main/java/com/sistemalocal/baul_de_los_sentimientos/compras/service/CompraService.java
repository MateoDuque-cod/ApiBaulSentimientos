package com.sistemalocal.baul_de_los_sentimientos.compras.service;

import java.util.List;
import java.util.Optional;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraResponseDTO;

public interface CompraService {

    CompraResponseDTO createCompra(CompraRequestDto requestDto);
    
    List<CompraResponseDTO> getAll();

    Optional<CompraResponseDTO> getCompraById(int id);

    CompraResponseDTO updateCompra(int id, CompraRequestDto requestDTO);

}