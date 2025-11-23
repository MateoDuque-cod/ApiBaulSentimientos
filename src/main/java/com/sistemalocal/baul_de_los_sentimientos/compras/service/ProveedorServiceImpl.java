package com.sistemalocal.baul_de_los_sentimientos.compras.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.ProveedorRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.ProveedorResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Proveedor;
import com.sistemalocal.baul_de_los_sentimientos.compras.entities.Telefono;
import com.sistemalocal.baul_de_los_sentimientos.compras.repository.CompraRepository;
import com.sistemalocal.baul_de_los_sentimientos.compras.repository.ProveedorRepository;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;
    private final CompraRepository compraRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository,
            CompraRepository compraRepository) {
        this.proveedorRepository = proveedorRepository;
        this.compraRepository = compraRepository;
    }

    @Override
    @Transactional
    public ProveedorResponseDTO createProveedor(ProveedorRequestDTO requestDTO) {
        if (requestDTO.getNombre() == null || requestDTO.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (proveedorRepository.existsByNombre(requestDTO.getNombre())) {
            throw new IllegalArgumentException("Ya existe un proveedor con ese nombre");
        }

        Proveedor proveedor = new Proveedor();
        proveedor.setNombre(requestDTO.getNombre());
        proveedor.setDireccion(requestDTO.getDireccion());
        proveedor.setEmail(requestDTO.getEmail());
        proveedor.setActivo(true);

        if (requestDTO.getTelefonos() != null) {
            List<Telefono> telefonos = new ArrayList<>();
            for (String numero : requestDTO.getTelefonos()) {
                if (numero != null && !numero.isBlank()) {
                    Telefono telefono = new Telefono();
                    telefono.setNumero(numero);
                    telefono.setProveedor(proveedor);
                    telefonos.add(telefono);
                }
            }
            proveedor.setTelefonos(telefonos);
        }

        Proveedor proveedorGuardado = proveedorRepository.save(proveedor);
        return ProveedorResponseDTO.fromEntity(proveedorGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProveedorResponseDTO> getAll() {
        return proveedorRepository.findAll().stream()
                .map(ProveedorResponseDTO::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProveedorResponseDTO> getProveedorById(int id) {
        return proveedorRepository.findById(id)
                .map(ProveedorResponseDTO::fromEntity);
    }

    @Override
    @Transactional
    public ProveedorResponseDTO updateProveedor(int id, ProveedorRequestDTO requestDTO) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proveedor no encontrado"));

        if (requestDTO.getNombre() != null && !requestDTO.getNombre().isBlank()) {
            if (!requestDTO.getNombre().equals(proveedor.getNombre()) &&
                    proveedorRepository.existsByNombre(requestDTO.getNombre())) {
                throw new IllegalArgumentException("Ya existe un proveedor con ese nombre");
            }
            proveedor.setNombre(requestDTO.getNombre());
        }

        if (requestDTO.getDireccion() != null) {
            proveedor.setDireccion(requestDTO.getDireccion());
        }

        if (requestDTO.getEmail() != null) {
            proveedor.setEmail(requestDTO.getEmail());
        }

        if (requestDTO.getTelefonos() != null) {
            
            proveedor.getTelefonos().clear();

            for (String numero : requestDTO.getTelefonos()) {
                if (numero != null && !numero.isBlank()) {
                    Telefono telefono = new Telefono();
                    telefono.setNumero(numero);
                    telefono.setProveedor(proveedor);
                    proveedor.getTelefonos().add(telefono);
                }
            }
        }

        Proveedor proveedorActualizado = proveedorRepository.save(proveedor);
        return ProveedorResponseDTO.fromEntity(proveedorActualizado);
    }

    @Override
    @Transactional
    public ProveedorResponseDTO deleteProveedor(int id) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proveedor no encontrado"));

        if (compraRepository.existsByProveedorId(id)) {
            throw new IllegalArgumentException(
                    "No se puede eliminar el proveedor porque tiene compras asociadas");
        }

        proveedorRepository.delete(proveedor);
        return ProveedorResponseDTO.fromEntity(proveedor);
    }

    @Override
    @Transactional
    public ProveedorResponseDTO disableProveedor(int id) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proveedor no encontrado"));

        proveedor.setActivo(false);
        Proveedor proveedorDesactivado = proveedorRepository.save(proveedor);
        return ProveedorResponseDTO.fromEntity(proveedorDesactivado);
    }
}