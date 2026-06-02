package com.UnMagd.servicioMedico.dtos;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;


public class AppointmentTypeDtos {
    public record CreateAppointmentTypeRequest(
        @NotBlank    String name,
        @NotBlank    String description,
        @NotBlank    int durationInMinutes
    ) {
    }

    public record AppointmentTypeResponse(
        UUID id,
        String name,
        String description,
        int durationInMinutes
    ) {}

    
}
