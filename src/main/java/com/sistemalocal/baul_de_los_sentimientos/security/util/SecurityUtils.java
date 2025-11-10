package com.sistemalocal.baul_de_los_sentimientos.security.util;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public final class SecurityUtils {

    private SecurityUtils() {
        // Constructor privado para evitar la instanciación
    }

    public static String getNombreUsuarioFromToken() {
        // Lógica para extraer el nombre de usuario del token JWT
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {

            return null;
        }
        return auth.getName();
    }

}
