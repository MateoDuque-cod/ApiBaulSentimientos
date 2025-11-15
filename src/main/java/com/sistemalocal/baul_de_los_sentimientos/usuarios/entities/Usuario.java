package com.sistemalocal.baul_de_los_sentimientos.usuarios.entities;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuario")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class Usuario {

    @Id
    @Column(name = "usuario_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", length = 80, nullable = false)
    private String nombre;

    @Column(name = "nombre_usuario", length = 20, nullable = false, unique = true)
    private String nombreUsuario;

    @JsonIgnore
    @Column(name = "contrasena", length = 200, nullable = false)
    private String contrasena;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "activo")
    private Boolean activo;

    @OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonIgnoreProperties("usuario")
    private List<UsuarioRol> usuarioRoles = new ArrayList<>();

    @PrePersist
    protected void generarFecha() {
        this.fechaCreacion = LocalDateTime.now();
    }

    @JsonIgnore
    public List<TipoRol> getRoles() {
        return usuarioRoles.stream()
                .map(usuaRol -> usuaRol.getRol().getTipoRol())
                .toList();
    }

    public void agregarRol(Rol rol) {

        if (this.usuarioRoles == null) {
            this.usuarioRoles = new ArrayList<>();
        }

        boolean rolExiste = this.usuarioRoles.stream()
                .map(ur -> ur.getRol().getTipoRol())
                .anyMatch(tr -> tr == rol.getTipoRol());

        if (!rolExiste) {
            UsuarioRol usuarioRol = new UsuarioRol(this, rol);
            this.usuarioRoles.add(usuarioRol);
        }

    }

}
