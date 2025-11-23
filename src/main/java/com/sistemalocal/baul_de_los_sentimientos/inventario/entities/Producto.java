package com.sistemalocal.baul_de_los_sentimientos.inventario.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "producto_id")
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "descripcion", length = 255)
    private String descripcion;

    @Column(name = "margen", nullable = false)
    private BigDecimal margen = BigDecimal.ZERO;

    @Column(name = "precio_venta", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioVenta = BigDecimal.ZERO;

    @Column(name = "costo_promedio", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoPromedio = BigDecimal.ZERO;

    @Column(name = "disponible")
    private Boolean disponible;

    @Column(name = "stock_minimo", nullable = false)
    private int stockMinimo = 0;

    @Column(name = "stock_disponible", nullable = false)
    private int stockDisponible = 0;

    @OneToMany(mappedBy = "producto", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductoCategoria> productoCategorias = new ArrayList<>();

    @OneToMany(mappedBy = "combo", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductoCompone> componentesComoCombo = new ArrayList<>();

    @OneToMany(mappedBy = "producto", fetch = FetchType.LAZY)
    private List<ProductoCompone> componentesComoProducto = new ArrayList<>();

    @Column(name = "fecha_vencimiento")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaVencimiento;

    @Column(name = "fecha_creacion")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime fechaModificacion;

    @PrePersist
    protected void asignarFechaCreacion() {
        this.fechaCreacion = LocalDateTime.now();
        if (this.disponible == null) {
            this.disponible = true;
        }
    }

    @PreUpdate
    protected void asignarFechaModificacion() {
        this.fechaModificacion = LocalDateTime.now();
    }

    public void agregarCategoria(Categoria categoria) {
        ProductoCategoria productoCategoria = new ProductoCategoria();
        productoCategoria.setProducto(this);
        productoCategoria.setCategoria(categoria);
        this.productoCategorias.add(productoCategoria);
    }

    public void removerCategoria(Categoria categoria) {
        this.productoCategorias.removeIf(pc -> pc.getCategoria().equals(categoria));
    }

    public void agregarComponente(Producto componente, int cantidad) {
        ProductoCompone pc = new ProductoCompone();
        pc.setCombo(this); // Este producto es el combo
        pc.setProducto(componente); // El produco parte del combo
        pc.setCantidad(cantidad);
        this.componentesComoCombo.add(pc);
    }

    public void removerComponente(Producto componente) {
        this.componentesComoCombo.removeIf(pc -> pc.getProducto().equals(componente));
    }

    public boolean esCombo() {
        return !this.componentesComoCombo.isEmpty();
    }
}