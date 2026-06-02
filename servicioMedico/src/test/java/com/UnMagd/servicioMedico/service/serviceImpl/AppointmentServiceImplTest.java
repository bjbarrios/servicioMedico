package com.UnMagd.servicioMedico.service.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.Collections;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.assertj.core.api.Assertions.assertThat;

import com.UnMagd.servicioMedico.dtos.AppointmentDtos.AppointmentCancelRequest;
import com.UnMagd.servicioMedico.dtos.AppointmentDtos.AppointmentCompleteRequest;
import com.UnMagd.servicioMedico.dtos.AppointmentDtos.AppointmentResponse;
import com.UnMagd.servicioMedico.dtos.AppointmentDtos.CreateAppointmentRequest;
import com.UnMagd.servicioMedico.entities.Appointment;
import com.UnMagd.servicioMedico.entities.AppointmentType;
import com.UnMagd.servicioMedico.entities.Doctor;
import com.UnMagd.servicioMedico.entities.DoctorSchedule;
import com.UnMagd.servicioMedico.entities.Office;
import com.UnMagd.servicioMedico.entities.Patient;
import com.UnMagd.servicioMedico.exceptions.BusinessException;
import com.UnMagd.servicioMedico.exceptions.ConflictException;
import com.UnMagd.servicioMedico.repositories.AppointmentRepository;
import com.UnMagd.servicioMedico.repositories.AppointmentTypeRepository;
import com.UnMagd.servicioMedico.repositories.DoctorRepository;
import com.UnMagd.servicioMedico.repositories.DoctorScheduleRepository;
import com.UnMagd.servicioMedico.repositories.OfficeRepository;
import com.UnMagd.servicioMedico.repositories.PatientRepository;

import enums.AppointmentStatus;
import enums.OfficeStatus;
import enums.PatientStatus;


public class AppointmentServiceImplTest {
    @Mock AppointmentRepository appointmentRepository;

    @Mock AppointmentTypeRepository typeRepository;

    @Mock DoctorRepository doctorRepository;

    @Mock PatientRepository patientRepository;

    @Mock OfficeRepository officeRepository;

    @Mock DoctorScheduleRepository scheduleRepository;

    @InjectMocks AppointmentServiceImpl appointmentService;

    private UUID doctorId, patientId, officeId, typeId;

    private Doctor doctor;

    private Patient patient;

    private Office office;

    private AppointmentType type;

    @BeforeEach
    void setUp() {

        doctorId = UUID.randomUUID();
        patientId = UUID.randomUUID();
        officeId = UUID.randomUUID();
        typeId = UUID.randomUUID();

        doctor = Doctor.builder()
            .id(doctorId)
            .name("Omaidel polo")
            .phone("3014975842")
            .numberDocument("123456789")
            .typeDocument("Cc")
            .email("oscar@gmail.com")
            .build();

        patient = Patient.builder()
            .id(patientId)
            .name("Pedro Perez")
            .email("pepe@gmail.com")
            .phone("3124567890")
            .numberDocument("987654321")
            .typeDocument("Cc")
            .guardianName("Maria Perez")
            .guardianPhone("3109876543")
            .status(PatientStatus.ACTIVE)
            .build();

        office = Office.builder()
            .id(officeId)
            .name("consultorio 1")
            .location("101")
            .status(OfficeStatus.ACTIVE)
            .build();

        type = AppointmentType.builder()
            .id(typeId)
            .name("Cardiology")
            .description("General cardiology consultation")
            .durationInMinutes(30)
            .build();

    }

    @Test
    void shouldCreateAppointmentAndCalculateEndAtCorrectly(){

        Instant startAt = Instant.parse("2026-12-01T10:00:00Z");
        Instant endAtTest = startAt.plus(30, ChronoUnit.MINUTES);

        CreateAppointmentRequest request = new CreateAppointmentRequest(
                startAt, doctorId, patientId, officeId, typeId);

        Appointment savedAppointment = Appointment.builder()
                .id(UUID.randomUUID())
                .doctor(doctor)
                .patient(patient)
                .office(office)
                .appointmentType(type)
                .startAt(startAt)
                .endAt(endAtTest)
                .build();
        
        LocalTime startShift = LocalTime.of(8, 0);   
        LocalTime endShift = LocalTime.of(18, 0);

        DoctorSchedule fakeSchedule = DoctorSchedule.builder()
                .doctor(doctor)
                .dayOfWeek(DayOfWeek.TUESDAY)
                .startAt(startShift)
                .endAt(endShift)
                .build();


        when(doctorRepository.findById(doctorId)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(patientId)).thenReturn(Optional.of(patient));
        when(officeRepository.findById(officeId)).thenReturn(Optional.of(office));
        when(typeRepository.findById(typeId)).thenReturn(Optional.of(type));
        when(scheduleRepository.findByDoctorIdAndDayOfWeek(eq(doctorId), any(java.time.DayOfWeek.class)))
                .thenReturn(java.util.List.of(fakeSchedule));
        when(scheduleRepository.isWithinWorkingHours(
                eq(doctor.getId()), any(DayOfWeek.class), any(LocalTime.class), any(LocalTime.class))).thenReturn(true);
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(savedAppointment);

        AppointmentResponse response = appointmentService.create(request);

        assertThat(response).isNotNull();
        assertThat(response.doctorName()).isEqualTo("Omaidel polo");
        assertThat(response.endAt()).isEqualTo(endAtTest);
        verify(doctorRepository, times(1)).findById(doctorId);
        verify(patientRepository, times(1)).findById(patientId);
        verify(officeRepository, times(1)).findById(officeId);
        verify(typeRepository, times(1)).findById(typeId);
        verify(appointmentRepository, times(1)).save(any(Appointment.class));
    }

    @Test
    void shouldThrowExceptionWhenAppointmentIsInThePast(){

        Instant startAt = Instant.now().minus(1, ChronoUnit.HOURS);

        CreateAppointmentRequest request = new CreateAppointmentRequest(
            startAt, doctorId, patientId, officeId, typeId);
            
        when(doctorRepository.findById(doctorId)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(patientId)).thenReturn(Optional.of(patient));
        when(officeRepository.findById(officeId)).thenReturn(Optional.of(office));
        when(typeRepository.findById(typeId)).thenReturn(Optional.of(type));

        Exception error = assertThrows(BusinessException.class, () -> {
            appointmentService.create(request);
        });

        assertThat(error.getMessage()).isEqualTo("Appointment can not be created in the past");
        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void shouldThrowExceptionWhenDoctorHasOverlappingAppointment(){

        Instant startAt = Instant.parse("2026-12-01T10:00:00Z");

        CreateAppointmentRequest request = new CreateAppointmentRequest(
            startAt, doctorId, patientId, officeId, typeId);
            
        LocalTime startShift = LocalTime.of(8, 0);
        LocalTime endShift = LocalTime.of(18, 0);

        DoctorSchedule fakeSchedule = DoctorSchedule.builder()
                .doctor(doctor)
                .dayOfWeek(DayOfWeek.TUESDAY)
                .startAt(startShift)
                .endAt(endShift)
                .build();

        when(doctorRepository.findById(doctorId)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(patientId)).thenReturn(Optional.of(patient));
        when(officeRepository.findById(officeId)).thenReturn(Optional.of(office));
        when(typeRepository.findById(typeId)).thenReturn(Optional.of(type));

        when(scheduleRepository.findByDoctorIdAndDayOfWeek(eq(doctorId), any(DayOfWeek.class)))
                .thenReturn(List.of(fakeSchedule));
        when(scheduleRepository.isWithinWorkingHours(
                eq(doctorId), any(DayOfWeek.class), any(LocalTime.class), any(LocalTime.class)))
                .thenReturn(true);

        when(appointmentRepository.existsOverlappingDoctorAppointment(eq(doctorId), eq(request.startAt()), any(Instant.class)))
            .thenReturn(true);

        Exception error = assertThrows(ConflictException.class, () -> {
            appointmentService.create(request);
        });

        assertThat(error.getMessage()).isEqualTo("Doctor is already booked for this time slot");
        verify(appointmentRepository, never()).save(any(Appointment.class));

    }

    @Test
    void shouldThrowExceptionWhenOfficeHasOverlappingAppointment(){

        Instant startAt = Instant.parse("2026-12-01T10:00:00Z");
        
        CreateAppointmentRequest request = new CreateAppointmentRequest(
                startAt, doctorId, patientId, officeId, typeId);

        LocalTime startShift = LocalTime.of(8, 0);
        LocalTime endShift = LocalTime.of(18, 0);

        DoctorSchedule fakeSchedule = DoctorSchedule.builder()
                .doctor(doctor)
                .dayOfWeek(DayOfWeek.TUESDAY)
                .startAt(startShift)
                .endAt(endShift)
                .build();

        when(doctorRepository.findById(doctorId)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(patientId)).thenReturn(Optional.of(patient));
        when(officeRepository.findById(officeId)).thenReturn(Optional.of(office));
        when(typeRepository.findById(typeId)).thenReturn(Optional.of(type));

        when(scheduleRepository.findByDoctorIdAndDayOfWeek(eq(doctorId), any(DayOfWeek.class)))
                .thenReturn(List.of(fakeSchedule));
        when(scheduleRepository.isWithinWorkingHours(
                eq(doctorId), any(DayOfWeek.class), any(LocalTime.class), any(LocalTime.class)))
                .thenReturn(true);

        when(appointmentRepository.existsOverlappingOfficeAppointment(eq(officeId), eq(request.startAt()), any(Instant.class)))
                .thenReturn(true);

        Exception error = assertThrows(ConflictException.class, () -> {
            appointmentService.create(request);
        });

        assertThat(error.getMessage()).isEqualTo("Office is already booked for this time slot");
        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void shouldThrowExceptionWhenAppointmentIsOutsideDoctorSchedule(){

        Instant startAt = Instant.now().plus(1, ChronoUnit.DAYS);
        DayOfWeek requestedDay = startAt.atZone(ZoneId.systemDefault()).getDayOfWeek();

        CreateAppointmentRequest request = new CreateAppointmentRequest(
            startAt, doctorId, patientId, officeId, typeId);
            
        when(doctorRepository.findById(doctorId)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(patientId)).thenReturn(Optional.of(patient));
        when(officeRepository.findById(officeId)).thenReturn(Optional.of(office));
        when(typeRepository.findById(typeId)).thenReturn(Optional.of(type));
        when(scheduleRepository.findByDoctorIdAndDayOfWeek(doctorId, requestedDay))
            .thenReturn(Collections.emptyList());

        Exception error = assertThrows(BusinessException.class, () -> {
            appointmentService.create(request);
        });

        assertThat(error.getMessage()).isEqualTo("The doctor does not work on the chosen day");
        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void shouldCancelAppointmentSuccessfully(){
        
        UUID appointmentId = UUID.randomUUID();
        AppointmentCancelRequest cancelRequest = new AppointmentCancelRequest("Patient could not come");
        
        Appointment appointment = Appointment.builder()
            .id(appointmentId)
            .status(AppointmentStatus.SCHEDULED)
            .doctor(doctor)
            .patient(patient)
            .build();

        when(appointmentRepository.findById(appointmentId)).thenReturn(Optional.of(appointment));
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);

        AppointmentResponse response = appointmentService.cancel(appointmentId, cancelRequest);

        assertThat(response).isNotNull();
        assertThat(response.status()).isEqualTo(AppointmentStatus.CANCELLED);
        verify(appointmentRepository, times(1)).findById(appointmentId);
        verify(appointmentRepository, times(1)).save(any(Appointment.class));
    }

    @Test
    void shouldCompleteAppointmentSuccessfully(){

        UUID appointmentId = UUID.randomUUID();
        AppointmentCompleteRequest completeRequest = new AppointmentCompleteRequest("Everything normal");
        
        Instant pastStartAt = Instant.now().minus(1, ChronoUnit.HOURS);
        
        Appointment appointment = Appointment.builder()
            .id(appointmentId)
            .status(AppointmentStatus.CONFIRMED) 
            .startAt(pastStartAt)
            .doctor(doctor)
            .patient(patient)
            .build();

        when(appointmentRepository.findById(appointmentId)).thenReturn(Optional.of(appointment));
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);

        AppointmentResponse response = appointmentService.complete(appointmentId, completeRequest);

        assertThat(response).isNotNull();
        assertThat(response.status()).isEqualTo(AppointmentStatus.COMPLETED);
        verify(appointmentRepository, times(1)).save(any(Appointment.class));
    }

    @Test
    void shouldMarkAppointmentAsNoShowSuccessfully(){

        UUID appointmentId = UUID.randomUUID();
        
        Instant pastStartAt = Instant.now().minus(2, ChronoUnit.HOURS);
        
        Appointment appointment = Appointment.builder()
            .id(appointmentId)
            .status(AppointmentStatus.CONFIRMED) 
            .startAt(pastStartAt)
            .doctor(doctor)
            .patient(patient)
            .build();

        when(appointmentRepository.findById(appointmentId)).thenReturn(Optional.of(appointment));
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);

        AppointmentResponse response = appointmentService.markNoShow(appointmentId);

        assertThat(response).isNotNull();
        assertThat(response.status()).isEqualTo(AppointmentStatus.NO_SHOW);
        verify(appointmentRepository, times(1)).save(any(Appointment.class));
    }
}
