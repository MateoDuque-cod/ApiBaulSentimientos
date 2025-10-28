package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;

import org.springframework.stereotype.Service;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.RolRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class RolService implements RolServiceInterface {

    private final RolRepository rolRepository;

    public RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public Rol buscarRolPorTipo(String tipoRol) {

        Rol rol = rolRepository.findByTipoRol(tipoRol);

        if (rol == null) {

            throw new IllegalArgumentException("Rol "+tipoRol +" no encontrado ");
        }

        return rol;
    }

}
