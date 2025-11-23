package com.sistemalocal.baul_de_los_sentimientos.inventario.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sistemalocal.baul_de_los_sentimientos.compras.entities.DetalleCompra;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "entrada_inventario")
public class EntradaInventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "entrada_id")
    private Integer entradaId;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @Column(name = "costo_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoUnitario = BigDecimal.ZERO;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad = 0;

    @Column(name = "fecha_ingreso", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime fechaIngreso;

    @Column(name = "fecha_modificacion")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime fechaModificacion;

    @Column(name = "motivo", length = 50, nullable = false)
    private String motivo;

    @OneToOne
    @JoinColumn(name = "detalle_compra_id", unique = true)
    private DetalleCompra detalleCompra;

    @PrePersist
    protected void asignarFechaIngreso() {
        this.fechaIngreso = LocalDateTime.now();
    }

    @PreUpdate
    protected void asignarFechaModificacion() {
        this.fechaModificacion = LocalDateTime.now();
    }

}
