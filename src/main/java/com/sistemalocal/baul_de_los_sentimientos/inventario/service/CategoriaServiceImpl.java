package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.CategoriaRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.CategoriaResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Categoria;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.CategoriaRepository;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepo;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepo) {
        this.categoriaRepo = categoriaRepo;
    }

    @Override
    public CategoriaResponseDTO createCategoria(CategoriaRequestDTO requestDTO) {

        if (requestDTO.getNombre() == null || requestDTO.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException("El nombre de categoría es obligatorio");
        }

        if (categoriaRepo.existsByNombre(requestDTO.getNombre().trim())) {
            throw new IllegalArgumentException("Ya existe una categoría con ese nombre");
        }

        Categoria categoria = new Categoria();
        categoria.setNombre(requestDTO.getNombre().trim());
        categoria.setActivo(true);

        categoriaRepo.save(categoria);

        return CategoriaResponseDTO.fromEntity(categoria);
    }

    @Override
    public List<CategoriaResponseDTO> getAll() {
        return categoriaRepo.findAll().stream()
                .map(CategoriaResponseDTO::fromEntity).toList();
    }

    @Override
    public Optional<CategoriaResponseDTO> getById(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID de categoría inválido");
        }
        return categoriaRepo.findById(id).map(CategoriaResponseDTO::fromEntity);
    }

    @Override
    public CategoriaResponseDTO updateCategoria(Integer id, CategoriaRequestDTO requestDTO) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID de categoría inválido");
        }

        Categoria categoria = categoriaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        if (requestDTO.getNombre() != null) {
            String nombre = requestDTO.getNombre().trim();
            if (nombre.isEmpty()) {
                throw new IllegalArgumentException("El nombre no puede estar vacío");
            }
            categoria.setNombre(nombre);
        }

        if (requestDTO.getActivo() != null) {
            categoria.setActivo(requestDTO.getActivo());
        }

        categoriaRepo.save(categoria);
        return CategoriaResponseDTO.fromEntity(categoria);
    }

    @Override
    public CategoriaResponseDTO disableCategoria(Integer id) {

        Categoria categoria = categoriaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        categoria.setActivo(false);

        categoriaRepo.save(categoria);
        
        return CategoriaResponseDTO.fromEntity(categoria);
    }

}