package com.sistemalocal.baul_de_los_sentimientos.inventario.entities;

import java.time.LocalDateTime;

import com.sistemalocal.baul_de_los_sentimientos.compras.entities.CompraDetalle;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Usuario;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "entrada_inventario")
public class EntradaInventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "entrada_id")
    private Integer id;

    @Column(name = "cantidad",  nullable = false)
    private int cantidad;

    @Column(name = "fecha_ingreso")
    private LocalDateTime fechaIngreso;

    @Column(name =  "motivo")
    @Enumerated(EnumType.STRING)
    private Motivo motivo;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "detalle_compra_id")
    private CompraDetalle compraDetalle;

   /*  @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;*/

}
