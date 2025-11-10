package com.sistemalocal.baul_de_los_sentimientos.usuarios.entities;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuario_rol")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class UsuarioRol {

    @Id
    @Column(name = "usuario_rol_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rol_id", nullable = false)
    private Rol rol;

    public UsuarioRol(Usuario usuario, Rol rol) {
        this.usuario = usuario;
        this.rol = rol;
        
        // esta validacion es para evitar el error de referencia nula
        if (usuario.getUsuarioRoles() == null) {
            usuario.setUsuarioRoles(new ArrayList<>());
        }
        usuario.getUsuarioRoles().add(this);
        
        if (rol.getUsuarioRol() == null) {
            rol.setUsuarioRol(new ArrayList<>());
        }
        rol.getUsuarioRol().add(this);
    }
}
