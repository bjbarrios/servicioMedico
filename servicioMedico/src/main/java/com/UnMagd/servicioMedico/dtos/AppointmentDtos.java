package com.UnMagd.servicioMedico.dtos;

import java.time.Instant;
import java.util.UUID;

import enums.AppointmentStatus;
import jakarta.validation.constraints.NotNull;

public class AppointmentDtos {

    public record CreateAppointmentRequest(
            @NotNull Instant startAt,
            @NotNull UUID patientId,
            @NotNull UUID doctorId,
            @NotNull UUID officeId,
            @NotNull UUID appointmentTypeId
    ) {
    }

    public record AppointmentCancelRequest(
            @NotNull(message = "Cancellation Reason is required") String reason
    ) {
    }

    public record AppointmentCompleteRequest(
            @NotNull(message = "Completion Notes are required") String notes
    ) {
    }

    public record AppointmentResponse(
            UUID id,
            Instant startAt,
            Instant endAt,
            AppointmentStatus status,
            String reason,
            Instant createdAt,
            Instant updatedAt,
            UUID doctorId,
            String doctorName,
            UUID patientId,
            String patientName,
            UUID officeId,
            String officeLocation,
            UUID appointmentTypeId,
            String appointmentTypeName
    ) {
    }

}
