package com.sistemalocal.baul_de_los_sentimientos.security.jwt;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;


import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;

@Service
public class JwtUtilService {

     @Value("${clave.jwt}")
     private  String claveJwt;
     
     private static final long JWT_TIME_VALIDITY = 1000L * 60 * 60 * 2; // 2 horas
   

    private Key getKey() {
        return Keys.hmacShaKeyFor(claveJwt.getBytes());
    }

    public String generarToken(UserDetails userDetails) {

        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + JWT_TIME_VALIDITY))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validarToken(String token, UserDetails userDetails) {

        String nombreUsuario = extractToken(token, Claims::getSubject);

        Date expiration = extractToken(token, Claims::getExpiration);

        return nombreUsuario.equals(userDetails.getUsername()) && expiration.after(new Date());

    }

    private <T> T extractToken(String token, Function<Claims, T> resolver) {

        try{

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return resolver.apply(claims);
        }
        catch (Exception e) {
         throw new IllegalArgumentException("Token JWT invalido: " + e.getMessage());
        }

    }

    public String extractNombreUsuarioToken(String token) {

        return extractToken(token, Claims::getSubject);

    }
}