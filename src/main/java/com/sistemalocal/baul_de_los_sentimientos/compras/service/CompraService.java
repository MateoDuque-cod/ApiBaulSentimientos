package com.sistemalocal.baul_de_los_sentimientos.compras.service;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraResponseDto;

public interface CompraService {

    CompraResponseDto createCompra(CompraRequestDto requestDto);

    

}
