package com.UnMagd.servicioMedico.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.UnMagd.servicioMedico.entities.AppointmentType;

public interface  AppointmentTypeRepository extends JpaRepository<AppointmentType, UUID> {
    
}
