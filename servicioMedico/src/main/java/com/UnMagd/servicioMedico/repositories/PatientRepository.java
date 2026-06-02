package com.UnMagd.servicioMedico.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.UnMagd.servicioMedico.entities.Patient;

public interface PatientRepository extends JpaRepository<Patient, UUID> {

}
