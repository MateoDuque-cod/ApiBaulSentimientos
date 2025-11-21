package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.util.List;
import java.util.Optional;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.CategoriaRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.CategoriaResponseDTO;

public interface CategoriaService {

    CategoriaResponseDTO createCategoria(CategoriaRequestDTO requestDTO);

    List<CategoriaResponseDTO> getAll();

    Optional<CategoriaResponseDTO> getById(Integer id);

    CategoriaResponseDTO updateCategoria(Integer id, CategoriaRequestDTO requestDTO);

    CategoriaResponseDTO disableCategoria(Integer id);

}
