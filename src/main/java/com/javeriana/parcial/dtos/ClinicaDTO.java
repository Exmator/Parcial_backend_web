package com.javeriana.parcial.dtos;

import com.javeriana.parcial.model.Clinica;
import com.javeriana.parcial.model.Doctor;
import com.javeriana.parcial.repository.ClinicaRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClinicaDTO {

    private long id_clinica;
    private String nombre;
    private String direccion;
    private int cantidad_camas;
    private String telefono;
    private String ciudad;
    private Date fecha_creacion;
    private List<Doctor> doctores = new ArrayList<>();
}
