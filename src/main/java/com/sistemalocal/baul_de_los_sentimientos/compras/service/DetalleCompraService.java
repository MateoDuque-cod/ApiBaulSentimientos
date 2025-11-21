package com.sistemalocal.baul_de_los_sentimientos.compras.service;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.DetalleCompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.DetalleCompraResponseDto;

public interface DetalleCompraService {

    DetalleCompraResponseDto createDetalleCompra(DetalleCompraRequestDto requestDto);

    DetalleCompraResponseDto updateDetalleCompra(int id, DetalleCompraRequestDto requestDto);


}
