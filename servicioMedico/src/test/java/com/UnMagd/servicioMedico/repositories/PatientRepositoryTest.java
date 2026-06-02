package com.UnMagd.servicioMedico.repositories;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import static org.assertj.core.api.Assertions.assertThat;

import com.UnMagd.servicioMedico.entities.Patient;

import enums.PatientStatus;

public class PatientRepositoryTest {
    @Autowired PatientRepository patientRepository;

    @Test
    void shouldFindById(){

        Patient patient = Patient.builder()
            .name("Oscar Turizo")
            .numberDocument("123456789")
            .typeDocument("Cc")
            .guardianName("Valeria Turizo")
            .guardianPhone("3147594213")
            .email("oscar@gmail.com")
            .phone("3014975842")
            .status(PatientStatus.ACTIVE)
            .build();

        patientRepository.save(patient);

        Optional<Patient> foundPatient = patientRepository.findById(patient.getId());

        assertThat(foundPatient.get().getId()).isNotNull();
        assertThat(foundPatient.get().getName()).isEqualTo("Oscar Turizo");
        assertThat(foundPatient.get().getEmail()).isEqualTo("oscar@gmail.com");
        assertThat(foundPatient.get().getStatus()).isEqualTo(PatientStatus.ACTIVE);
    }
}
