package com.sistemalocal.baul_de_los_sentimientos.usuarios.validators;

import org.springframework.stereotype.Component;

import com.sistemalocal.baul_de_los_sentimientos.usuarios.dto.UsuarioRequestDTO;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.repository.UsuarioRepository;

@Component
public class UsuarioValidator {

     private final UsuarioRepository usuarioRepository;

    public UsuarioValidator(UsuarioRepository usuarioRepository) {
        
        this.usuarioRepository = usuarioRepository;
    }

    public void validarRegistro(UsuarioRequestDTO dto) {

        // nombre obligatorio
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }

        // nombre de usuaurio obligatorio
        if (dto.getNombreUsuario() == null || dto.getNombreUsuario().isBlank()) {
            throw new IllegalArgumentException("El nombre de usuario es obligatorio.");
        }

        String nombreUsuarioNormalizado = dto.getNombreUsuario().trim().toUpperCase();

        // nombres de usuarios duplicados
        if (usuarioRepository.existsByNombreUsuario(nombreUsuarioNormalizado)) {
            throw new IllegalArgumentException("El usuario [" + dto.getNombreUsuario() + "] ya existe.");
        }

        // rol obligatorio
        if (dto.getRol() == null) {
            throw new IllegalArgumentException("Debe asignar un rol.");
        }

        // contraseña vacia, o nula
        if (dto.getContrasena() == null || dto.getContrasena().isBlank()) {
            throw new IllegalArgumentException("Debe ingresar una contraseña.");
        }
        //validacion de la longitud de la contraseña
        if (dto.getContrasena().length() < 4) {
            throw new IllegalArgumentException("La contraseña debe tener mas de 4 caracteres.");
        }
    }


    public void validarActualizacion(Integer id, UsuarioRequestDTO dto, Usuario actual) {

        // nombre vacio
        if (dto.getNombre() != null && dto.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        // nombreUsuario
        if (dto.getNombreUsuario() != null && !dto.getNombreUsuario().isBlank()) {

            String nuevoNombreU = dto.getNombreUsuario().trim().toUpperCase();

            String actualNombreU = actual.getNombreUsuario().toUpperCase();

            // evitar espacios y cambios de case
            if (!nuevoNombreU.equals(actualNombreU)) {

                if (usuarioRepository.existsByNombreUsuarioAndIdNot(nuevoNombreU, id)) {
                    throw new IllegalArgumentException(
                        "El usuario [" + dto.getNombreUsuario() + "] ya existe."
                    );
                }
            }
        }

        // contraseña
        if (dto.getContrasena() != null && !dto.getContrasena().isBlank()) {

            if (dto.getContrasena().length() < 4) {
                throw new IllegalArgumentException("La contraseña debe tener mínimo 4 caracteres.");
            }
        }

        
    }


}
