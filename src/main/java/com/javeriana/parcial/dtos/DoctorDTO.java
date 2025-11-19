package com.javeriana.parcial.dtos;

import com.javeriana.parcial.model.Clinica;
import com.javeriana.parcial.model.Doctor;
import com.javeriana.parcial.repository.DoctorRepository;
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
public class DoctorDTO {

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    DoctorRepository doctorRepository;

    private long id_doctor;
    private String nombre;
    private String especialidad;
    private String email;
    private String telefono;
    private Date fecha_contratacion;
    private Clinica clinica;

    public DoctorDTO get(long id_doctor){
        Optional<Doctor> doctorOptional = doctorRepository.findById(id_doctor);
        DoctorDTO doctorDTO = null;
        if (doctorOptional.isPresent()){
            doctorDTO = modelMapper.map(doctorOptional.get(), DoctorDTO.class);
        }
        return doctorDTO;
    }

    public List<DoctorDTO> get(){
        List<Doctor> doctores = (List<Doctor>) doctorRepository.findAll();
        return doctores.stream()
                .map(doctor -> modelMapper.map(doctor, DoctorDTO.class))
                .toList();
    }
}
