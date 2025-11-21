package com.sistemalocal.baul_de_los_sentimientos.compras.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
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

        if (proveedorRepository.existsByNombre(requestDTO.getNombre()) ||
                proveedorRepository.existsByEmail(requestDTO.getEmail())) {

            throw new IllegalArgumentException("Ya hay un proveedor con estos datos.");
        }

        Proveedor p = new Proveedor();
        p.setNombre(requestDTO.getNombre());
        p.setDireccion(requestDTO.getDireccion());
        p.setEmail(requestDTO.getEmail());
        p.setActivo(true);

        List<Telefono> lista = new ArrayList<>();
        Telefono t = new Telefono();

        List<String> tels = requestDTO.getTelefonos();

        if (tels != null) {
            if (tels.size() > 0)
                t.setNum1(tels.get(0));
            if (tels.size() > 1)
                t.setNum2(tels.get(1));
            if (tels.size() > 2)
                t.setNum3(tels.get(2));
        }
        t.setProveedor(p);

        lista.add(t);

        p.setTelefonos(lista);

        Proveedor proveedorSave = proveedorRepository.save(p);

        return ProveedorResponseDTO.fromEntity(proveedorSave);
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

        Proveedor p = proveedorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proveedor con id " + id + " no encontrado."));

        if (requestDTO.getNombre() != null && !requestDTO.getNombre().isBlank()) {

            if (!requestDTO.getNombre().equals(p.getNombre()) &&
                    proveedorRepository.existsByNombre(requestDTO.getNombre())) {
                throw new IllegalArgumentException("Ya hay un proveedor con este nombre.");
            }
            p.setNombre(requestDTO.getNombre());
        }

        if (requestDTO.getEmail() != null && !requestDTO.getEmail().isBlank()) {

            if (!requestDTO.getEmail().equals(p.getEmail()) &&
                    proveedorRepository.existsByEmail(requestDTO.getEmail())) {
                throw new IllegalArgumentException("El email ya se encuentra registrado.");
            }
            p.setEmail(requestDTO.getEmail());
        }

        if (requestDTO.getDireccion() != null && !requestDTO.getDireccion().isBlank()) {

            p.setDireccion(requestDTO.getDireccion());
        }

        if (requestDTO.getTelefonos() != null) {

            List<String> tels = requestDTO.getTelefonos();
            Telefono t;
            if (p.getTelefonos().isEmpty()) {
                t = new Telefono();
                p.getTelefonos().add(t);
            } else {
                t = p.getTelefonos().get(0);
            }

            if (tels.size() > 0)
                t.setNum1(tels.get(0));
            if (tels.size() > 1)
                t.setNum2(tels.get(1));
            if (tels.size() > 2)
                t.setNum3(tels.get(2));

            t.setProveedor(p);
        }

        Proveedor pUpdate = proveedorRepository.save(Objects.requireNonNull(p));

        return ProveedorResponseDTO.fromEntity(pUpdate);
    }

    @Override
    @Transactional
    public ProveedorResponseDTO deleteProveedor(int id) {

        Proveedor p = proveedorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Proveedor con id [" + id + "] no encontrado."));

        if (compraRepository.existsByProveedorId(id)) {
            throw new IllegalArgumentException(
                    "No puedes eliminar este proveedor, porque tiene compras asociadas.\nSolo puedes desactivarlo.");
        }
        proveedorRepository.delete(Objects.requireNonNull(p));

        return ProveedorResponseDTO.fromEntity(p);
    }

    @Override
    @Transactional
    public ProveedorResponseDTO disableProveedor(int id) {

        Proveedor p = proveedorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proveedor con id: [" + id + "] no encontrado."));

        p.setActivo(false);

        Proveedor pDisable = proveedorRepository.save(p);

        return ProveedorResponseDTO.fromEntity(pDisable);
    }

}
