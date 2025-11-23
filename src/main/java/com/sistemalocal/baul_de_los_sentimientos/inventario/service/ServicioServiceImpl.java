package com.sistemalocal.baul_de_los_sentimientos.inventario.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ServicioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.dtos.ServicioResponseDTO;
import com.sistemalocal.baul_de_los_sentimientos.inventario.entities.Servicio;
import com.sistemalocal.baul_de_los_sentimientos.inventario.repository.ServicioRepository;
import com.sistemalocal.baul_de_los_sentimientos.security.util.SecurityUtils;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRepository;

@Service
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepo;
    private final UsuarioRepository usuarioRepo;

    public ServicioServiceImpl(ServicioRepository servicioRepo, UsuarioRepository usuarioRepo) {
        this.servicioRepo = servicioRepo;
        this.usuarioRepo = usuarioRepo;
    }

    @Override
    @Transactional
    public ServicioResponseDTO createServicio(ServicioRequestDTO requestDTO) {

        if (requestDTO.getNombre() == null || requestDTO.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (requestDTO.getPrecio() == null || requestDTO.getPrecio().compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException("El precio debe ser mayor o igual a 0");

        }

        String nombreUsuario = SecurityUtils.getNombreUsuarioFromToken();
        Usuario usuario = usuarioRepo.findByNombreUsuario(nombreUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Servicio servicio = new Servicio();
        servicio.setNombre(requestDTO.getNombre().trim());
        servicio.setPrecio(requestDTO.getPrecio());
        servicio.setActivo(true);
        servicio.setUsuario(usuario);

        servicioRepo.save(servicio);

        return ServicioResponseDTO.fromEntity(servicio);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ServicioResponseDTO> getAll() {
        return servicioRepo.findAll().stream()
                .map(ServicioResponseDTO::fromEntity).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ServicioResponseDTO> getById(Integer id) {

        return servicioRepo.findById(id).map(ServicioResponseDTO::fromEntity);
    }

    @Override
    @Transactional
    public ServicioResponseDTO updateServicio(Integer id, ServicioRequestDTO requestDTO) {

        Servicio servicio = servicioRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        if (requestDTO.getNombre() != null)
            servicio.setNombre(requestDTO.getNombre().trim());
        if (requestDTO.getPrecio() != null)
            servicio.setPrecio(requestDTO.getPrecio());
        if (requestDTO.getActivo() != null)
            servicio.setActivo(requestDTO.getActivo());

        servicioRepo.save(servicio);
        return ServicioResponseDTO.fromEntity(servicio);
    }

    @Override
    @Transactional
    public ServicioResponseDTO disableServicio(Integer id) {

        Servicio servicio = servicioRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
        servicio.setActivo(false);
        servicioRepo.save(servicio);
        return ServicioResponseDTO.fromEntity(servicio);
    }

}
