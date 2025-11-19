package com.sistemalocal.baul_de_los_sentimientos.compras.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "telefono")
public class Telefono {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "telefono_id")
    private Integer id;

    @Column(name = "numero1", length = 20)
    private String num1;

    @Column(name = "numero2", length = 20)
    private String num2;

    @Column(name = "numero3", length = 20)
    private String num3;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id")
    private Proveedor proveedor;
}
