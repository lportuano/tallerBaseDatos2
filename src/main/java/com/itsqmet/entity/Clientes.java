package com.itsqmet.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Clientes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String correo;
    private String telefono;
}