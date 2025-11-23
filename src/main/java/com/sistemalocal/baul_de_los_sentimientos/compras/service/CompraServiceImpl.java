package com.sistemalocal.baul_de_los_sentimientos.compras.service;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.CompraResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.DetalleCompraRequestDto;
import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Compra;
import com.sistemalocal.baul_de_los_sentimientos.compras.entities.DetalleCompra;
import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Proveedor;
import com.sistemalocal.baul_de_los_sentimientos.compras.repository.CompraRepository;
import com.sistemalocal.baul_de_los_sentimientos.compras.repository.ProveedorRepository;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.EntradaInventarioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Producto;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.ProductoRepository;
import com.sistemalocal.baul_de_los_sentimientos.inventario.service.EntradaInventarioService;
import com.sistemalocal.baul_de_los_sentimientos.security.util.SecurityUtils;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class CompraServiceImpl implements CompraService {

    private final CompraRepository compraRepo;
    private final ProveedorRepository proveedorRepo;
    private final ProductoRepository productoRepo;
    private final EntradaInventarioService entradaInventarioService;
    private final UsuarioRepository usuarioRepo;

    public CompraServiceImpl(CompraRepository compraRepo, ProveedorRepository proveedorRepo,
            ProductoRepository productoRepo,EntradaInventarioService entradaInventarioService, UsuarioRepository usuarioRepo) {
        this.compraRepo = compraRepo;
        this.proveedorRepo = proveedorRepo;
        this.productoRepo = productoRepo;
        this.entradaInventarioService = entradaInventarioService;
        this.usuarioRepo = usuarioRepo;
    }

    @Override
    @Transactional
    public CompraResponseDTO createCompra(CompraRequestDto requestDto) {
        if (requestDto.getProveedorId() == null) {
            throw new IllegalArgumentException("El proveedor es obligatorio");
        }
        if (requestDto.getFechaCompra() == null) {
            throw new IllegalArgumentException("La fecha de compra es obligatoria");
        }
        if (requestDto.getDetalles() == null || requestDto.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("La compra debe tener productos");
        }

        Proveedor proveedor = proveedorRepo.findById(requestDto.getProveedorId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        String nombreUsuario = SecurityUtils.getNombreUsuarioFromToken();
        Usuario usuario = usuarioRepo.findByNombreUsuario(nombreUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Compra compra = new Compra();
        compra.setProveedor(proveedor);
        compra.setUsuario(usuario);
        compra.setFechaCompra(requestDto.getFechaCompra());
        compra.setMetodoPago(requestDto.getMetodoPago());
        compra.setEstado("COMPLETADA");

        // AGREGAR DETALLES DIRECTAMENTE A LA COMPRA
        for (DetalleCompraRequestDto detalleDto : requestDto.getDetalles()) {
            Producto producto = productoRepo.findById(detalleDto.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + detalleDto.getProductoId()));

            DetalleCompra detalle = new DetalleCompra();
            detalle.setProducto(producto);
            detalle.setCantidad(detalleDto.getCantidad());
            detalle.setPrecioUnitario(detalleDto.getPrecioUnitario());
            detalle.calcularSubtotal();
            compra.agregarDetalle(detalle);
        }

        Compra compraGuardada = compraRepo.save(compra);

        for (DetalleCompra detalle : compraGuardada.getDetalles()) {
            EntradaInventarioRequestDTO entradaRequest = new EntradaInventarioRequestDTO();
            entradaRequest.setProductoId(detalle.getProducto().getId());
            entradaRequest.setCantidad(detalle.getCantidad());
            entradaRequest.setCostoUnitario(detalle.getPrecioUnitario());
            entradaRequest.setDetalleCompraId(detalle.getId());
            entradaRequest.setMotivo("COMPRA");

            entradaInventarioService.createEntrada(entradaRequest);
        }

        Compra compraConDetalles = compraRepo.findByIdWithDetalles(compraGuardada.getId())
                .orElseThrow(() -> new RuntimeException("Error al cargar compra con detalles"));

        return CompraResponseDTO.fromEntity(compraConDetalles);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompraResponseDTO> getAll() {
        return compraRepo.findAllWithDetalles().stream()
                .map(CompraResponseDTO::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CompraResponseDTO> getCompraById(int id) {
        return compraRepo.findByIdWithDetalles(id)
                .map(CompraResponseDTO::fromEntity);
    }

    @Override
    @Transactional
    public CompraResponseDTO cancelarCompra(Integer id) {
        Compra compra = compraRepo.findByIdWithDetalles(id)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada"));

        for (DetalleCompra detalle : compra.getDetalles()) {
            revertirEntradaInventario(detalle);
        }

        compra.setEstado("CANCELADA");
        Compra compraCancelada = compraRepo.save(compra);

        Compra compraConDetalles = compraRepo.findByIdWithDetalles(compraCancelada.getId())
                .orElse(compraCancelada);

        return CompraResponseDTO.fromEntity(compraConDetalles);
    }

    private void revertirEntradaInventario(DetalleCompra detalle) {
        EntradaInventarioRequestDTO entradaRequest = new EntradaInventarioRequestDTO();
        entradaRequest.setProductoId(detalle.getProducto().getId());
        entradaRequest.setCantidad(-detalle.getCantidad());
        entradaRequest.setCostoUnitario(detalle.getPrecioUnitario());
        entradaRequest.setMotivo("CANCELACION DE COMPRA");

        entradaInventarioService.createEntrada(entradaRequest);
    }
}