package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.util.List;
import java.util.Optional;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ProductoRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ProductoResponseDTO;

public interface ProductoService {

    ProductoResponseDTO createProducto(ProductoRequestDTO requestDTO);

    List<ProductoResponseDTO> getAll();

    Optional<ProductoResponseDTO> getById(Integer id);

    ProductoResponseDTO updateProducto(Integer id, ProductoRequestDTO requestDTO);

    ProductoResponseDTO disableProducto(Integer id);

}
