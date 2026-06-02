package com.UnMagd.servicioMedico.mappers;

import java.time.Instant;

import com.UnMagd.servicioMedico.dtos.AppointmentDtos.AppointmentResponse;
import com.UnMagd.servicioMedico.dtos.AppointmentDtos.CreateAppointmentRequest;
import com.UnMagd.servicioMedico.entities.Appointment;
import com.UnMagd.servicioMedico.entities.AppointmentType;
import com.UnMagd.servicioMedico.entities.Doctor;
import com.UnMagd.servicioMedico.entities.Office;
import com.UnMagd.servicioMedico.entities.Patient;

public class AppointmentMapper {

    public static Appointment toEntity( 
        CreateAppointmentRequest request, 
        Doctor doctor, Patient patient,
        Office office, AppointmentType appointmentType
    )
        {
        return Appointment.builder()
                .startAt(request.startAt())
                .patient(patient)
                .doctor(doctor)
                .appointmentType(appointmentType)
                .office(office)
                .createdAt(Instant.now())
                .status(enums.AppointmentStatus.SCHEDULED)
                .build();
    }

    public static AppointmentResponse toResponse(Appointment appointment) {
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getStartAt(),
                appointment.getEndAt(),
                appointment.getStatus(),
                appointment.getReason(),
                appointment.getCreatedAt(),
                appointment.getUpdatedAt(),
                appointment.getDoctor() != null ? appointment.getDoctor().getId() : null,
                appointment.getDoctor() != null ? appointment.getDoctor().getName() : null,
                appointment.getPatient() != null ? appointment.getPatient().getId() : null,
                appointment.getPatient() != null ? appointment.getPatient().getName() : null,
                appointment.getOffice() != null ? appointment.getOffice().getId() : null,
                appointment.getOffice() != null ? appointment.getOffice().getLocation() : null,
                appointment.getAppointmentType() != null ? appointment.getAppointmentType().getId() : null,
                appointment.getAppointmentType() != null ? appointment.getAppointmentType().getName() : null
        );
    }
}