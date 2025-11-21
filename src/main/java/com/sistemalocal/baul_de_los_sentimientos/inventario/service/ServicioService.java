package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.util.List;
import java.util.Optional;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ServicioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ServicioResponseDTO;

public interface ServicioService {

    ServicioResponseDTO createServicio(ServicioRequestDTO requestDTO);

    List<ServicioResponseDTO> getAll();

    Optional<ServicioResponseDTO> getById(Integer id);

    ServicioResponseDTO updateServicio(Integer id, ServicioRequestDTO requestDTO);

    ServicioResponseDTO disableServicio(Integer id);

}
