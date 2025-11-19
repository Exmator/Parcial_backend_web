package com.javeriana.parcial.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_doctor;

    private String nombre;
    private String especialidad;
    private String email;
    private String telefono;
    private Date fecha_contratacion;

    @ManyToOne
    @JoinColumn(name = "id_clinica",referencedColumnName = "id_doctor", unique = false, nullable = false)
    private Clinica clinica;
}
