package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Producto;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.ProductoComponeRepository;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PrecioComboService {

    private final ProductoRepository productoRepo;
    private final ProductoComponeRepository productoComponeRepo;

    public void actualizarPrecioCombo(Integer comboId) {
        BigDecimal costoTotal = calcularCostoTotalCombo(comboId);
        Producto combo = obtenerCombo(comboId);

        combo.setCostoPromedio(costoTotal);
        combo.setPrecioVenta(costoTotal.multiply(combo.getMargen()));
    }

    private BigDecimal calcularCostoTotalCombo(Integer comboId) {
        return productoComponeRepo.findByComboId(comboId).stream()
                .map(pc -> pc.getProducto().getCostoPromedio()
                        .multiply(BigDecimal.valueOf(pc.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private Producto obtenerCombo(Integer comboId) {
        return productoRepo.findById(comboId)
                .orElseThrow(() -> new RuntimeException("Combo no encontrado"));
    }
}
