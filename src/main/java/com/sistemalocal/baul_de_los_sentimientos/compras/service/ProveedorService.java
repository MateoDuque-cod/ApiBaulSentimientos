package com.sistemalocal.baul_de_los_sentimientos.compras.service;

import java.util.List;
import java.util.Optional;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.ProveedorRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.ProveedorResponseDTO;

public interface ProveedorService {

    ProveedorResponseDTO createProveedor(ProveedorRequestDTO requestDTO);

    List<ProveedorResponseDTO> getAll();

    Optional<ProveedorResponseDTO> getProveedorById(int id);

    ProveedorResponseDTO updateProveedor(int id, ProveedorRequestDTO requestDTO);

    ProveedorResponseDTO deleteProveedor(int id);
    // solo si no tiene compras asociadas

    ProveedorResponseDTO disableProveedor(int id);

}
