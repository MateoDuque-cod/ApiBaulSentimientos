package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.EntradaInventario;

@Repository
public interface EntradaInventarioRepository extends JpaRepository<EntradaInventario, Integer> {

    List<EntradaInventario> findByProductoId(Integer productoId);

    List<EntradaInventario> findByUsuarioId(Integer usuarioId);

}
