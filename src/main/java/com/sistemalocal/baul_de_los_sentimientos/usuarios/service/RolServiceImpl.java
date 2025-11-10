package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import org.springframework.stereotype.Service;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.TipoRol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.RolRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class RolServiceImpl implements RolService {

    private final RolRepository rolRepository;

    public RolServiceImpl(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public Rol buscarPorTipoRol(TipoRol tipoRol) {
        return rolRepository.findByTipoRol(tipoRol)
                .orElseThrow(() -> new IllegalArgumentException("Rol " + tipoRol + " no encontrado"));
    }

}
