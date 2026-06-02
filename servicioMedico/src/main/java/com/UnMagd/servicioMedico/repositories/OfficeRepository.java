package com.UnMagd.servicioMedico.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.UnMagd.servicioMedico.entities.Office;

public interface  OfficeRepository extends JpaRepository<Office, UUID> {

}
