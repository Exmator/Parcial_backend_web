package com.javeriana.parcial.repository;

import com.javeriana.parcial.model.Doctor;
import org.springframework.data.repository.CrudRepository;

public interface DoctorRepository extends CrudRepository<Doctor, Long> {
}
