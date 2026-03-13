package com.itsqmet.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Inventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String insumo;
    private Integer cantidad;
    private String proveedor;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Productos producto;
}