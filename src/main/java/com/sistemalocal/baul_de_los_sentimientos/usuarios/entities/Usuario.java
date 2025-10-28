package com.sistemalocal.baul_de_los_sentimientos.usuarios.entities;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuario")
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
    private boolean activo;

    @OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY)
    private List<UsuarioRol> usuarioRol = new ArrayList<>();

    @PrePersist
    protected void generarFecha() {
        this.fechaCreacion = LocalDateTime.now();
    }


}
