package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.util.List;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ComponeDTO;

public interface ProductoComponeService {

    ComponeDTO createProductoCombo(Integer comboId, ComponeDTO requestDTO);

    List<ComponeDTO> getProductosDelCombo(Integer comboId);

    void deleteProductoDeCombo(Integer comboId, Integer productoId);

    ComponeDTO updateProductoDeCombo(Integer comboId, Integer productoId, int nuevaCantidad);
}
