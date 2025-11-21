package com.sistemalocal.baul_de_los_sentimientos.compras.service;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.DetalleCompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.DetalleCompraResponseDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Compra;
import com.sistemalocal.baul_de_los_sentimientos.compras.entities.DetalleCompra;
import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Proveedor;
import com.sistemalocal.baul_de_los_sentimientos.compras.repository.CompraRepository;
import com.sistemalocal.baul_de_los_sentimientos.compras.repository.ProveedorRepository;

import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Producto;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.ProductoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Service
public class CompraServiceImpl implements CompraService {

    private CompraRepository compraRepository;
    private ProveedorRepository proveedorRepository;
    private ProductoRepository productoRepository;

   
    public CompraServiceImpl(CompraRepository compraRepository,
        ProveedorRepository proveedorRepository, ProductoRepository productoRepository) {
        this.compraRepository = compraRepository;
        this.proveedorRepository = proveedorRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    @Transactional
    public CompraResponseDTO createCompra(CompraRequestDto requestDto) {

        
        // valido y llamo al proveedor
        Proveedor proveedor = proveedorRepository.findById(Objects.requireNonNull(requestDto.getProveedorId()))
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        // creo la compra
        Compra compra = new Compra();
        compra.setProveedor(proveedor);
        compra.setFechaCompra(requestDto.getFechaCompra());
        compra.setMetodoPago(requestDto.getMetodoPago());
        compra.setFechaCreacion(LocalDateTime.now());

        BigDecimal totalCompra = BigDecimal.ZERO;

        // aqui se procesan todos los detalles
        for (DetalleCompraRequestDto detalleDto : requestDto.getDetalles()) {
            Producto producto = productoRepository.findById(Objects.requireNonNull(detalleDto.getProductoId()))
                    .orElseThrow(() -> new RuntimeException("Producto"
                            + detalleDto.getProductoId() + "no encontrado."));

            // creacion del detalle de la compra
            DetalleCompra detalle = new DetalleCompra();
            detalle.setProducto(producto);
            detalle.setCantidad(detalleDto.getCantidad());
            detalle.setPrecioUnitario(detalleDto.getPrecioUnitario());
            detalle.calcularSubtotal();

            compra.agregarDetalle(detalle);
            totalCompra = totalCompra.add(detalle.getSubtotal());

            // ACTUALIZAR EL STOCK DEL PRODUCTO
            producto.setStockDisponible(producto.getStockDisponible() + detalleDto.getCantidad());

            // Actualizar el costo promedio
            actualizarCostoPromedio(producto,
                    detalleDto.getCantidad(),
                    detalleDto.getPrecioUnitario());

            productoRepository.save(producto);

        }

        compra.setTotalCompra(totalCompra);
        Compra compraGuardada = compraRepository.save(compra);

        return null;
    }

    private void actualizarCostoPromedio(Producto producto, int cantidad, BigDecimal precioUnitario) {

        // stock antes de hacer la compra
        int stockAnterior = producto.getStockDisponible() - cantidad;
        BigDecimal costoActual = producto.getCostoPromedio();

        // <= 0; mientras tanto como prevencion a errores de stock. cambiar a ==
        // cuando garantice que stock nunca < 0
        if (stockAnterior <= 0) {
            producto.setCostoPromedio(precioUnitario);
        } else {
            BigDecimal totalActual = costoActual.multiply(new BigDecimal(stockAnterior));
            BigDecimal totalNuevo = precioUnitario.multiply(new BigDecimal(cantidad));
            BigDecimal totalFinal = totalActual.add(totalNuevo);
            BigDecimal nuevoCostoPromedio = totalFinal.divide(BigDecimal.valueOf(
                    stockAnterior + cantidad), 2, RoundingMode.HALF_UP);

            producto.setCostoPromedio(nuevoCostoPromedio);

        }

    }


    @Override
    public List<CompraResponseDTO> getAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAll'");
    }

    @Override
    public Optional<CompraResponseDTO> getCompraById(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCompraById'");
    }

    @Override
    public CompraResponseDTO updateCompra(int id, CompraRequestDto requestDTO) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateCompra'");
    }

}