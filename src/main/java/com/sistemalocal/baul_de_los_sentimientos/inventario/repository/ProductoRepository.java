package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entitties.Producto;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entitties.TipoProducto;

import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer>{

    Optional<Producto> findByNombreProducto(String nombreProducto);

    Optional<Producto> findByIdProducto(Integer IdProducto);

    List<Producto> getAll(TipoProducto tipoProducto);

}
