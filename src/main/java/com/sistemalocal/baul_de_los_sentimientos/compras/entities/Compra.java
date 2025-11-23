package com.sistemalocal.baul_de_los_sentimientos.compras.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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

    @Column(name = "fecha_compra")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaCompra;

    @Column(name = "total_compra", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalCompra = BigDecimal.ZERO;

    @Column(name = "metodo_pago")
    private String metodoPago;

    @Column(name = "estado")
    private String estado;

    @Column(name = "fecha_creacion")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime fechaModificacion;

    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<DetalleCompra> detalles = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id", nullable = false)
    private Proveedor proveedor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public void calcularTotalCompra() {
        this.totalCompra = BigDecimal.ZERO;

        if (this.detalles != null && !this.detalles.isEmpty()) {
            for (DetalleCompra detalle : this.detalles) {
                if (detalle.getSubtotal() != null) {
                    this.totalCompra = this.totalCompra.add(detalle.getSubtotal());
                }
            }
        }
    }

    public void agregarDetalle(DetalleCompra detalleC) {
        this.detalles.add(detalleC);
        detalleC.setCompra(this);
        this.calcularTotalCompra();
    }

    @PrePersist
    protected void generarFechaCreacion() {
        this.fechaCreacion = LocalDateTime.now();
    }

    @PreUpdate
    protected void generarFechaModificacion() {
        this.fechaModificacion = LocalDateTime.now();
    }

}
