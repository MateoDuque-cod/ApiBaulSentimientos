package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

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

        if (requestDTO.getDetalleCompraId() != null) {

            DetalleCompra detalle = detalleCompraRepo.findById(requestDTO.getDetalleCompraId())
                    .orElseThrow(() -> new IllegalArgumentException("detalle de compra no encontrado."));

            e.setDetalleCompra(detalle);
            e.setMotivo("COMPRA");

        } else {

            if (requestDTO.getMotivo() == null || requestDTO.getMotivo().isBlank())
                throw new IllegalArgumentException("Debe digitar el motivo del ingreso manual.");
            e.setMotivo(requestDTO.getMotivo());
        }

        int nuevoStock = producto.getStockDisponible() + requestDTO.getCantidad();

        producto.setStockDisponible(nuevoStock);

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

        if (requestDTO.getCantidad() != null &&
                requestDTO.getCantidad() > 0 &&
                !requestDTO.getCantidad().equals(entrada.getCantidad())) {

            int diferencia = requestDTO.getCantidad() - entrada.getCantidad();

            producto.setStockDisponible(producto.getStockDisponible() + diferencia);
            productoRepo.save(producto);

            entrada.setCantidad(requestDTO.getCantidad());
        }

        if (requestDTO.getMotivo() != null) {
            entrada.setMotivo(requestDTO.getMotivo());
        }

        return EntradaInventarioResponseDTO.fromEntity(entrada);
    }

}
