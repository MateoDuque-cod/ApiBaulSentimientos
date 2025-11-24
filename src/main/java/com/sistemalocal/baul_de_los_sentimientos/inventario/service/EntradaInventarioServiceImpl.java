package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.compras.entities.DetalleCompra;
import com.sistemalocal.baul_de_los_sentimientos.compras.repository.DetalleCompraRepository;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.EntradaInventario;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Producto;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.EntradaInventarioRepository;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.ProductoRepository;
import com.sistemalocal.baul_de_los_sentimientos.security.util.SecurityUtils;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRepository;

@Service
public class EntradaInventarioServiceImpl implements EntradaInventarioService {

    private final EntradaInventarioRepository entradaRepo;
    private final ProductoRepository productoRepo;
    private final UsuarioRepository usuarioRepo;
    private final DetalleCompraRepository detalleCompraRepo;

    public EntradaInventarioServiceImpl(EntradaInventarioRepository entradaRepo, ProductoRepository productoRepo,
            UsuarioRepository usuarioRepo, DetalleCompraRepository detalleCompraRepo) {

        this.entradaRepo = entradaRepo;
        this.productoRepo = productoRepo;
        this.usuarioRepo = usuarioRepo;
        this.detalleCompraRepo = detalleCompraRepo;
    }

    private BigDecimal calcularCostoPromedio(Producto producto, int cantidadEntrada, BigDecimal costoUnitario) {

        int stockAnterior = producto.getStockDisponible();
        BigDecimal costoAnterior = producto.getCostoPromedio();
        BigDecimal totalAnterior = costoAnterior.multiply(BigDecimal.valueOf(stockAnterior));
        BigDecimal totalNuevo = costoUnitario.multiply(BigDecimal.valueOf(cantidadEntrada));

        BigDecimal totalCombinado = totalAnterior.add(totalNuevo);
        int stockTotal = stockAnterior + cantidadEntrada;

        if (stockTotal == 0)
            return BigDecimal.ZERO;
        return totalCombinado.divide(BigDecimal.valueOf(stockTotal), 2, RoundingMode.HALF_UP);

    }

    @Override
    @Transactional
    public EntradaInventarioResponseDTO createEntrada(EntradaInventarioRequestDTO requestDTO) {

        String nombreU = SecurityUtils.getNombreUsuarioFromToken();

        Usuario usuario = usuarioRepo.findByNombreUsuario(nombreU)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Producto producto = productoRepo.findById(requestDTO.getProductoId())
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado."));

        if (requestDTO.getCantidad() == null || requestDTO.getCantidad() <= 0)
            throw new IllegalArgumentException("la cantidad debe ser mayor que 0.");

        EntradaInventario e = new EntradaInventario();
        e.setUsuario(usuario);
        e.setProducto(producto);
        e.setCantidad(requestDTO.getCantidad());

        BigDecimal precioUnitario;
        if (requestDTO.getDetalleCompraId() != null) {

            DetalleCompra detalle = detalleCompraRepo.findById(requestDTO.getDetalleCompraId())
                    .orElseThrow(() -> new IllegalArgumentException("detalle de compra no encontrado."));

            precioUnitario = detalle.getPrecioUnitario();
            e.setDetalleCompra(detalle);
            e.setCostoUnitario(precioUnitario);
            e.setMotivo("COMPRA");

        } else {

            if (requestDTO.getMotivo() == null || requestDTO.getMotivo().isBlank())
                throw new IllegalArgumentException("Debe digitar el motivo del ingreso manual.");

            if (requestDTO.getCostoUnitario() == null)
                throw new IllegalArgumentException("El costo unitario del producto es obligatorio.");

            precioUnitario = requestDTO.getCostoUnitario();

            e.setMotivo(requestDTO.getMotivo());
            e.setCostoUnitario(precioUnitario);
        }

        BigDecimal nuevoCostoPromedio = calcularCostoPromedio(producto, requestDTO.getCantidad(), precioUnitario);

        int nuevoStock = producto.getStockDisponible() + requestDTO.getCantidad();
        producto.setStockDisponible(nuevoStock);
        producto.setCostoPromedio(nuevoCostoPromedio);
        producto.setPrecioVenta(nuevoCostoPromedio.multiply(producto.getMargen()));

        productoRepo.save(producto);
        entradaRepo.save(e);
        return EntradaInventarioResponseDTO.fromEntity(e);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EntradaInventarioResponseDTO> getAll() {

        return entradaRepo.findAll().stream()
                .map(EntradaInventarioResponseDTO::fromEntity).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EntradaInventarioResponseDTO> getById(Integer id) {

        return entradaRepo.findById(id)
                .map(EntradaInventarioResponseDTO::fromEntity);
    }

    @Override
    @Transactional
    public EntradaInventarioResponseDTO updateEntrada(Integer id, EntradaInventarioRequestDTO requestDTO) {

        EntradaInventario entrada = entradaRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Entrada de inventario con id [" + id + "] no encontrada."));

        Producto producto = entrada.getProducto();
        boolean cambioCosto = false;

        if (requestDTO.getCantidad() != null && requestDTO.getCantidad() > 0
                && !requestDTO.getCantidad().equals(entrada.getCantidad())) {

            int diferencia = requestDTO.getCantidad() - entrada.getCantidad();

            producto.setStockDisponible(producto.getStockDisponible() + diferencia);

            entrada.setCantidad(requestDTO.getCantidad());

            cambioCosto = true;
        }

        if (requestDTO.getCostoUnitario() != null && entrada.getDetalleCompra() == null
                && !requestDTO.getCostoUnitario().equals(entrada.getCostoUnitario())) {

            entrada.setCostoUnitario(requestDTO.getCostoUnitario());
            cambioCosto = true;
        }

        if (cambioCosto) {
            BigDecimal nuevoCosto = calcularCostoPromedio(producto,
                    entrada.getCantidad(), entrada.getCostoUnitario());

            producto.setCostoPromedio(nuevoCosto);

            producto.setPrecioVenta(nuevoCosto.multiply(producto.getMargen()));
        }

        if (requestDTO.getMotivo() != null && entrada.getDetalleCompra() == null) {

            entrada.setMotivo(requestDTO.getMotivo());
        }

        return EntradaInventarioResponseDTO.fromEntity(entrada);
    }

}
