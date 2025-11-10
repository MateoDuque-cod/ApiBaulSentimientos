package com.sistemalocal.baul_de_los_sentimientos.compras.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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

    @Column (name = "total_compra")
    private BigDecimal totalCompra;


    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CompraDetalle> detalles = new ArrayList<>();
    
    public void agregarDetalle(CompraDetalle detalleC) {
        this.detalles.add(detalleC);
        detalleC.setCompra(this);
    }

}
