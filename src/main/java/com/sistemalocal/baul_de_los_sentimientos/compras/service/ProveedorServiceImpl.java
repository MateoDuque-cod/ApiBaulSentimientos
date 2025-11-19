package com.sistemalocal.baul_de_los_sentimientos.compras.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.ProveedorRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.dtos.ProveedorResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.compras.repository.CompraRepository;
import com.sistemalocal.baul_de_los_sentimientos.compras.repository.ProveedorRepository;

@Service
public class ProveedorServiceImpl implements ProveedorService{

    private final ProveedorRepository proveedorRepository;

    private final CompraRepository compraRepository;


    public ProveedorServiceImpl(ProveedorRepository proveedorRepository,
        CompraRepository compraRepository){

        this.proveedorRepository = proveedorRepository;
        this.compraRepository = compraRepository;
    }

    @Override
    @Transactional
    public ProveedorResponseDTO createProveedor(ProveedorRequestDTO requestDTO) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createProveedor'");
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProveedorResponseDTO> getAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAll'");
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProveedorResponseDTO> getProveedorById(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getProveedorById'");
    }

    @Override
    @Transactional
    public ProveedorResponseDTO updateProveedor(int id, ProveedorRequestDTO requestDTO) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateProveedor'");
    }

    @Override
    @Transactional
    public ProveedorResponseDTO deleteProveedor(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteProveedor'");
    }

    @Override
    @Transactional
    public ProveedorResponseDTO disableProveedor(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'disableProveedor'");
    }


}
