package com.UnMagd.servicioMedico.entities;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "doctor_profiles")
@Data
@AllArgsConstructor 
@NoArgsConstructor
@Builder

public class DoctorProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String biography;

    @Column(nullable = false, name = "license_number")
    private String licenseNumber;

    @OneToOne(mappedBy = "doctorProfile")
    private Doctor doctor;

}
