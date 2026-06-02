package com.UnMagd.servicioMedico.repositories;

import java.time.DayOfWeek;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import static org.assertj.core.api.Assertions.assertThat;

import com.UnMagd.servicioMedico.entities.Doctor;
import com.UnMagd.servicioMedico.entities.DoctorSchedule;

public class DoctorScheduleRepositoryTest {
    @Autowired DoctorScheduleRepository doctorScheduleRepository;
    
    @Autowired DoctorRepository doctorRepository;

    @Test
    void shouldFindByDoctorIdAndDayOfWeek(){

        Doctor doctor = Doctor.builder()
            .name("Omaidel polo")
            .numberDocument("1577820022")
            .typeDocument("Cc")
            .phone("3214567890")
            .email("op@gmail.com")
            .build();

        doctorRepository.save(doctor);

        DoctorSchedule schedule1 = DoctorSchedule.builder()
            .dayOfWeek(DayOfWeek.FRIDAY)
            .doctor(doctor)
            .build();

        DoctorSchedule schedule2 = DoctorSchedule.builder()
            .dayOfWeek(DayOfWeek.MONDAY)
            .doctor(doctor)
            .build();

        doctorScheduleRepository.save(schedule1);
        doctorScheduleRepository.save(schedule2);

        List<DoctorSchedule> schedules = doctorScheduleRepository.findByDoctorIdAndDayOfWeek(doctor.getId(), DayOfWeek.FRIDAY);

        assertThat(schedules).isNotEmpty();
        assertThat(schedules).hasSize(1);
        DoctorSchedule foundSchedule = schedules.get(0);
        assertThat(foundSchedule.getDoctor().getName()).isEqualTo("Omaidel polo");
        assertThat(foundSchedule.getDayOfWeek()).isEqualTo(DayOfWeek.FRIDAY);
    }
}
