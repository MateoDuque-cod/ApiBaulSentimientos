package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.util.List;
import java.util.Optional;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioResponseDTO;

public interface EntradaInventarioService {

    EntradaInventarioResponseDTO createEntrada(EntradaInventarioRequestDTO requestDTO);

    List<EntradaInventarioResponseDTO> getAll();

    Optional<EntradaInventarioResponseDTO> getById(Integer id);

    EntradaInventarioResponseDTO updateEntrada(Integer id, EntradaInventarioRequestDTO requestDTO);

}
