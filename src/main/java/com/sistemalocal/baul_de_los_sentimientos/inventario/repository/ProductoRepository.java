package com.sistemalocal.baul_de_los_sentimientos.inventario.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Producto;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.TipoProducto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer>{

    Optional<Producto> findByNombreProducto(String nombreProducto);

    Optional<Producto> findByIdProducto(Integer IdProducto);

    List<Producto> getAll(TipoProducto tipoProducto);

}
