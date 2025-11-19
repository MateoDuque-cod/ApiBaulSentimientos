package com.sistemalocal.baul_de_los_sentimientos.compras.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "proveedor")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "proveedor_id")
    private Integer id;

    @Column(name = "nombre", length = 80)
    private String nombre;

    @Column(name = "direccion", length = 255)
    private String direccion;

    @Column(name = "activo")
    private Boolean activo;

    @Column(name = "email", length = 100, nullable = true)
    private String email;

    @OneToMany(mappedBy = "proveedor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Telefono> telefonos = new ArrayList<>();

    @Column(name = "fecha_creacion", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime fechaCreacion;

    @PrePersist
    protected void generarFecha() {
        this.fechaCreacion = LocalDateTime.now();
    }

    public void setTelFromString(List<String> tels) {
        this.telefonos.clear();
        if (tels == null || tels.isEmpty())
            return;

        Telefono tel = new Telefono();
        if (tels.size() > 0)
            tel.setNum1(tels.get(0));
        if (tels.size() > 1)
            tel.setNum2(tels.get(1));
        if (tels.size() > 2)
            tel.setNum3(tels.get(2));

        tel.setProveedor(this);
        this.telefonos.add(tel);
    }

    public List<String> getTelsFromString() {
        List<String> nums = new ArrayList<>();
        if (this.telefonos == null || this.telefonos.isEmpty())
            return nums;

        Telefono t = this.telefonos.get(0);
        if (t.getNum1() != null && !t.getNum1().isBlank())
            nums.add(t.getNum1());
        if (t.getNum2() != null && !t.getNum2().isBlank())
            nums.add(t.getNum2());
        if (t.getNum3() != null && !t.getNum3().isBlank())
            nums.add(t.getNum3());

        return nums;
    }

}
