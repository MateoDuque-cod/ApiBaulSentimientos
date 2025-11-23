package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ComponeDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Producto;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.ProductoCompone;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.ProductoComponeRepository;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.ProductoRepository;

@Service
public class ProductoComponeServiceImpl implements ProductoComponeService {

    private final ProductoComponeRepository productoComponeRepo;
    private final ProductoRepository productoRepo;
    private final PrecioComboService precioComboService;

    public ProductoComponeServiceImpl(
            ProductoComponeRepository productoComponeRepo,
            ProductoRepository productoRepo,
            PrecioComboService precioComboService) {

        this.productoComponeRepo = productoComponeRepo;
        this.productoRepo = productoRepo;
        this.precioComboService = precioComboService;
    }

    @Override
    @Transactional
    public ComponeDTO createProductoCombo(Integer comboId, ComponeDTO requestDTO) {

        if (requestDTO.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }

        Producto combo = productoRepo.findById(comboId)
                .orElseThrow(() -> new RuntimeException("Combo no encontrado"));

        Producto producto = productoRepo.findById(requestDTO.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (comboId.equals(requestDTO.getProductoId())) {
            throw new IllegalArgumentException("Un producto no puede ser parte de sí mismo");
        }

        boolean existe = productoComponeRepo
                .existsByComboIdAndProductoId(comboId, requestDTO.getProductoId());

        if (existe) {
            throw new IllegalArgumentException("El producto ya está en el combo");
        }

        ProductoCompone pc = new ProductoCompone();
        pc.setCombo(combo);
        pc.setProducto(producto);
        pc.setCantidad(requestDTO.getCantidad());

        productoComponeRepo.save(pc);
        precioComboService.actualizarPrecioCombo(comboId);

        return requestDTO;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComponeDTO> getProductosDelCombo(Integer comboId) {

        List<ProductoCompone> componentes = productoComponeRepo.findByComboId(comboId);

        List<ComponeDTO> resultado = new ArrayList<>();

        for (ProductoCompone pc : componentes) {
            ComponeDTO dto = new ComponeDTO();
            dto.setProductoId(pc.getProducto().getId());
            dto.setCantidad(pc.getCantidad());
            resultado.add(dto);
        }

        return resultado;
    }

    @Override
    @Transactional
    public void deleteProductoDeCombo(Integer comboId, Integer productoId) {

        boolean existe = productoComponeRepo.existsByComboIdAndProductoId(comboId, productoId);

        if (!existe) {
            throw new RuntimeException("El producto no está en el combo");
        }

        productoComponeRepo.deleteByComboIdAndProductoId(comboId, productoId);
        precioComboService.actualizarPrecioCombo(comboId);
    }

    @Override
    @Transactional
    public ComponeDTO updateProductoDeCombo(Integer comboId, Integer productoId, int nuevaCantidad) {

        if (nuevaCantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }

        ProductoCompone pc = productoComponeRepo
                .findByComboIdAndProductoId(comboId, productoId)
                .orElseThrow(() -> new RuntimeException("El producto no está en el combo"));

        pc.setCantidad(nuevaCantidad);
        productoComponeRepo.save(pc);

        precioComboService.actualizarPrecioCombo(comboId);

        ComponeDTO dto = new ComponeDTO();
        dto.setProductoId(productoId);
        dto.setCantidad(nuevaCantidad);

        return dto;
    }
}