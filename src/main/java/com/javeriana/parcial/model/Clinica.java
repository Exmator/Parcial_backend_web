package com.javeriana.parcial.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Clinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_clinica;

    private String nombre;
    private String direccion;
    private int cantidad_camas;
    private String telefono;
    private String ciudad;
    private Date fecha_creacion;

    @OneToMany(mappedBy = "Clinica")
    private List<Doctor> doctores = new ArrayList<>();
}
