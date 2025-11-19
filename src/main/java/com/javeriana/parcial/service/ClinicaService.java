package com.javeriana.parcial.service;

import com.javeriana.parcial.dtos.ClinicaDTO;
import com.javeriana.parcial.model.Clinica;
import com.javeriana.parcial.repository.ClinicaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClinicaService {

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    ClinicaRepository clinicaRepository;

    public ClinicaDTO get(long id_clinica){
        Optional<Clinica> clinicaOptional = clinicaRepository.findById(id_clinica);
        ClinicaDTO clinicaDTO = null;
        if (clinicaOptional.isPresent()){
            clinicaDTO = modelMapper.map(clinicaOptional.get(), ClinicaDTO.class);
        }
        return clinicaDTO;
    }

    public List<ClinicaDTO> get(){
        List<Clinica> clinicas = (List<Clinica>) clinicaRepository.findAll();
        return clinicas.stream()
                .map(clinica -> modelMapper.map(clinica, ClinicaDTO.class))
                .toList();
    }

    public ClinicaDTO save(ClinicaDTO clinicaDTO){
        Clinica clinica = modelMapper.map(clinicaDTO, Clinica.class);
        clinica = clinicaRepository.save(clinica);
        clinicaDTO.setId_clinica(clinica.getId_clinica());
        return clinicaDTO;
    }
}
