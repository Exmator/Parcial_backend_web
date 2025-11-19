package com.javeriana.parcial.controller;

import com.javeriana.parcial.dtos.ClinicaDTO;
import com.javeriana.parcial.service.ClinicaService;
import org.modelmapper.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@RestController
@RequestMapping("/api/clinicas")
@CrossOrigin(origins = {"http://localhost:4200"})
public class ClinicaController {
    @Autowired
    private ClinicaService clinicaService;

    @CrossOrigin
    @GetMapping( produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ClinicaDTO> get(){
        return clinicaService.get();
    }

    @CrossOrigin
    @GetMapping( value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ClinicaDTO get(@PathVariable long id){
        return clinicaService.get(id);
    }

    @CrossOrigin
    @GetMapping( produces = MediaType.APPLICATION_JSON_VALUE)
    public ClinicaDTO save(@RequestBody ClinicaDTO clinicaDTO) throws ValidationException {
        return clinicaService.save(clinicaDTO);
    }
}
