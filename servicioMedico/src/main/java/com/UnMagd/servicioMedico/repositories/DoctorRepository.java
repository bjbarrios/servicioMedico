package com.UnMagd.servicioMedico.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.UnMagd.servicioMedico.entities.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, UUID> {

    List<Doctor> findBySpecialtyId(UUID specialtyId);

}
