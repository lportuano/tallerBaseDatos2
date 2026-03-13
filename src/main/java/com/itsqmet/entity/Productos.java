package com.itsqmet.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Productos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Double precio;
    private String categoria;
}