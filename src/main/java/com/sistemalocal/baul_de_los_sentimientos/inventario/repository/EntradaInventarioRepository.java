package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.EntradaInventario;

public interface EntradaInventarioRepository extends JpaRepository<EntradaInventario, Integer> {

    List<EntradaInventario> findByProducto_ProductoId(Integer productoId);

    List<EntradaInventario> findByUsuario_UsuarioId(Integer usuarioId);
}
