package com.sistemalocal.baul_de_los_sentimientos.compras.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "compra")
public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "compra_id")
    private Integer id;

    @Column (name = "fecha_compra")
    private LocalDateTime fechaCompra;

    @Column (name = "total_compra", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalCompra;


    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("compra")
    private List<CompraDetalle> detalles = new ArrayList<>();

   /*@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;*/

        
    public void agregarDetalle(CompraDetalle detalleC) {
        this.detalles.add(detalleC);
        detalleC.setCompra(this);
    }


}
