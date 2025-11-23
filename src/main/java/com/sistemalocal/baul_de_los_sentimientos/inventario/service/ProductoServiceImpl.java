package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ProductoRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ProductoResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Categoria;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Producto;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.CategoriaRepository;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;
    public ProductoServiceImpl( ProductoRepository productoRepo,
            CategoriaRepository categoriaRepo) {

        this.productoRepo = productoRepo;
        this.categoriaRepo = categoriaRepo;
    }

    @Override
    @Transactional
    public ProductoResponseDTO createProducto(ProductoRequestDTO requestDTO) {
        if (requestDTO.getNombre() == null || requestDTO.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (productoRepo.existsByNombre(requestDTO.getNombre().trim())) {
            throw new IllegalArgumentException("Ya existe un producto con ese nombre");
        }

        Producto producto = new Producto();
        producto.setNombre(requestDTO.getNombre().trim());
        producto.setDescripcion(requestDTO.getDescripcion());
        producto.setMargen(requestDTO.getMargen());
        producto.setStockMinimo(requestDTO.getStockMinimo());
        producto.setFechaVencimiento(requestDTO.getFechaVencimiento());
        producto.setCostoPromedio(BigDecimal.ZERO);
        producto.setPrecioVenta(BigDecimal.ZERO);
        producto.setStockDisponible(0);
        producto.setDisponible(true);

        if (requestDTO.getCategoriaIds() != null && !requestDTO.getCategoriaIds().isEmpty()) {
            for (Integer categoriaId : requestDTO.getCategoriaIds()) {
                Categoria categoria = categoriaRepo.findById(categoriaId)
                        .orElseThrow(() -> new RuntimeException("Categoría no encontrada: " + categoriaId));
                producto.agregarCategoria(categoria);
            }
        }
        Producto pGuardado = productoRepo.save(producto);
        return ProductoResponseDTO.fromEntity(pGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> getAll() {
        return productoRepo.findAllWithCategorias()
                .stream()
                .map(ProductoResponseDTO::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductoResponseDTO> getById(Integer id) {
        return productoRepo.findByIdWithCategorias(id)
                .map(ProductoResponseDTO::fromEntity);
    }

    @Override
    @Transactional
    public ProductoResponseDTO updateProducto(Integer id, ProductoRequestDTO requestDTO) {

        Producto producto = productoRepo.findByIdWithCategorias(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (requestDTO.getNombre() != null && !requestDTO.getNombre().trim().isEmpty()) {
            producto.setNombre(requestDTO.getNombre().trim());
        }

        if (requestDTO.getDescripcion() != null) {
            producto.setDescripcion(requestDTO.getDescripcion());
        }

        if (requestDTO.getStockMinimo() != null) {
            producto.setStockMinimo(requestDTO.getStockMinimo());
        }

        if (requestDTO.getFechaVencimiento() != null) {
            producto.setFechaVencimiento(requestDTO.getFechaVencimiento());
        }

        if (requestDTO.getMargen() != null) {
            producto.setMargen(requestDTO.getMargen());
            producto.setPrecioVenta(producto.getCostoPromedio().multiply(requestDTO.getMargen()));
        }

        if (requestDTO.getCategoriaIds() != null) {

            producto.getProductoCategorias().clear();

            for (Integer categoriaId : requestDTO.getCategoriaIds()) {
                Categoria categoria = categoriaRepo.findById(categoriaId)
                        .orElseThrow(() -> new RuntimeException("Categoría no encontrada: " + categoriaId));
                producto.agregarCategoria(categoria);
            }
        }
        Producto productoActualizado = productoRepo.save(producto);

        return ProductoResponseDTO.fromEntity(productoActualizado);
    }

    @Override
    @Transactional
    public ProductoResponseDTO disableProducto(Integer id) {

        Producto producto = productoRepo.findByIdWithCategorias(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        producto.setDisponible(false);
        Producto productoDeshabilitado = productoRepo.save(producto);

        return ProductoResponseDTO.fromEntity(productoDeshabilitado);
    }
}