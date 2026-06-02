package com.UnMagd.servicioMedico.dtos;

import java.time.Instant;
import java.util.UUID;

public class ReportDtos {

    public record DoctorReportResponse(
        UUID doctorId,
        String doctorName,
        long completedAppointments
    ) {}

    public record OfficeOccupationResponse(
        UUID officeId,
        String officeName,
        String officeLocation,
        long occupiedMinutes
    ) {}

    public record NoShowPatientResponse(
        UUID patientId,
        String patientFullName,
        Long noShowAppointments, 
        Instant lastNoShowDate   
    ){}

    public record SpecialtyCancelationResponse(
        UUID specialtyId,
        String specialtyTitle,
        long canceledAppointments
    ) {}

    public record PatientReportResponse(
        UUID patientId,
        String patientName,
        long noShowAppointments,
        Instant lastNoShowDate
    ) {}
}
