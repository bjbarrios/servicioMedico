package com.UnMagd.servicioMedico.repositories;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import static org.assertj.core.api.Assertions.assertThat;

import com.UnMagd.servicioMedico.entities.Doctor;
import com.UnMagd.servicioMedico.entities.Specialty;

public class DoctorRepositoryTest {
    @Autowired DoctorRepository doctorRepository;

    @Autowired SpecialtyRepository specialtyRepository;

    @Test
    void shouldFindDoctorBySpecialty(){

        Specialty specialty1 = Specialty.builder()
            .title("Cardiology")
            .build();

        Specialty specialty2 = Specialty.builder()
            .title("Dermatology")
            .build();

        specialtyRepository.save(specialty1);
        specialtyRepository.save(specialty2);

        Doctor doctor1 = Doctor.builder()
            .name("Omaidel polo")
            .email("op@gmail.com")
            .numberDocument("1485262525")
            .typeDocument("Cc")
            .phone("3147852123")
            .specialty(specialty1)
            .build();

        Doctor doctor2 = Doctor.builder()
            .name("Manuel Choco")
            .email("manuel@gmail.com")
            .numberDocument("1234567890")
            .typeDocument("Cc")
            .phone("3147852123")
            .specialty(specialty2)
            .build();
        
        doctorRepository.save(doctor1);
        doctorRepository.save(doctor2);

        List<Doctor> doctors = doctorRepository.findBySpecialtyId(specialty1.getId());

        assertThat(doctors).isNotEmpty();
        assertThat(doctors).hasSize(1);
        Doctor foundDoctor = doctors.get(0);
        assertThat(foundDoctor.getName()).isEqualTo("Omaidel polo");
        assertThat(foundDoctor.getSpecialty().getTitle()).isEqualTo("Cardiology");        
    }
}
