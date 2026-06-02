package com.UnMagd.servicioMedico.service.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.UUID;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.assertj.core.api.Assertions.assertThat;

import com.UnMagd.servicioMedico.dtos.DoctorScheduleDtos.CreateDoctorScheduleRequest;
import com.UnMagd.servicioMedico.dtos.DoctorScheduleDtos.DoctorScheduleResponse;
import com.UnMagd.servicioMedico.exceptions.ConflictException;
import com.UnMagd.servicioMedico.entities.Doctor;
import com.UnMagd.servicioMedico.entities.DoctorProfile;
import com.UnMagd.servicioMedico.entities.DoctorSchedule;
import com.UnMagd.servicioMedico.entities.Specialty;
import com.UnMagd.servicioMedico.repositories.DoctorRepository;
import com.UnMagd.servicioMedico.repositories.DoctorScheduleRepository;


public class DoctorScheduleImplTest {
    @Mock private DoctorScheduleRepository scheduleRepository;

    @Mock private DoctorRepository doctorRepository;

    @InjectMocks private DoctorScheduleImpl scheduleService;

    @Test
    void shouldCreateDoctorSchedule(){

        LocalTime startAt = LocalTime.of(8, 0);
        LocalTime endAt = LocalTime.of(12, 0);

        CreateDoctorScheduleRequest request = new CreateDoctorScheduleRequest(
            DayOfWeek.FRIDAY, startAt, endAt);

        DoctorProfile profile = DoctorProfile.builder().licenseNumber("12345").biography("unimag 2022").build();
        
        UUID specialtyId = UUID.randomUUID();
        UUID doctorId = UUID.randomUUID();
        
        Specialty specialty = Specialty.builder().id(specialtyId).title("Cargiology").build();

        Doctor doctor = Doctor.builder()
            .id(doctorId)
            .name("Omaidel polo")
            .numberDocument("1457852012")
            .typeDocument("Cc")
            .phone("3147584890")
            .email("oscar@gmail.com")
            .doctorProfile(profile)
            .specialty(specialty)
            .build();

        DoctorSchedule savedSchedule = DoctorSchedule.builder()
            .dayOfWeek(DayOfWeek.FRIDAY)
            .startAt(startAt)
            .endAt(endAt)
            .doctor(doctor)
            .build();

        when(doctorRepository.findById(doctorId)).thenReturn(Optional.of(doctor));
        when(scheduleRepository.save(any(DoctorSchedule.class))).thenReturn(savedSchedule);

        DoctorScheduleResponse response = scheduleService.create(request, doctorId);

        assertThat(response).isNotNull();
        assertThat(response.dayOfWeek()).isEqualTo(DayOfWeek.FRIDAY);
        verify(doctorRepository, times(1)).findById(doctorId);
        verify(scheduleRepository, times(1)).save(any(DoctorSchedule.class));
    }

    @Test
    void shouldThrowExceptionWhenScheduleOverlaps(){

        LocalTime startAt = LocalTime.of(8, 0);
        LocalTime endAt = LocalTime.of(11, 0);

        CreateDoctorScheduleRequest request = new CreateDoctorScheduleRequest(
            DayOfWeek.FRIDAY, startAt, endAt);

        UUID doctorId = UUID.randomUUID();

        Doctor doctor = Doctor.builder()
            .id(doctorId)
            .name("Sara Gomez")
            .numberDocument("1457852012")
            .typeDocument("Cc")
            .phone("3147584890")
            .email("sara@gmail.com")
            .build();
            
        when(doctorRepository.findById(doctorId)).thenReturn(Optional.of(doctor));
        when(scheduleRepository.existsOverlappingSchedule(
            doctorId, request.dayOfWeek(), request.startAt(), request.endAt())).thenReturn(true);

        Exception error = assertThrows(ConflictException.class, ()->{
            scheduleService.create(request, doctorId);
        });

        assertThat(error.getMessage()).isEqualTo("An overlapping schedule already exists for this doctor on the selected day");
        verify(scheduleRepository, never()).save(any(DoctorSchedule.class));        
    }
}
