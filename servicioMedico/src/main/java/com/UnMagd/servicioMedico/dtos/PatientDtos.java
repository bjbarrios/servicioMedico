package com.UnMagd.servicioMedico.dtos;

import java.time.Instant;
import java.util.UUID;

import enums.PatientStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PatientDtos {

    public record CreatePatientRequest(
        @NotBlank String name,
        @Email @NotBlank String email,
        @NotBlank String phone,
        @NotBlank String numberDocument,
        @NotBlank String typeDocument,
        @NotBlank String guardianName,
        @NotBlank String guardianPhone,
        @NotNull PatientStatus status
    ) {}

    public record PatchPatientRequest(
        @NotBlank String name,
        @Email @NotBlank String email,
        @NotBlank String phone,
        @NotBlank String numberDocument,
        @NotBlank String typeDocument,
        @NotBlank String guardianName,
        @NotBlank String guardianPhone,
        @NotNull PatientStatus status
    ) {}

    public record UpdatePatientRequest(
        @NotBlank String name,
        @Email @NotBlank String email,
        @NotBlank String phone,
        @NotBlank String numberDocument,
        @NotBlank String typeDocument,
        @NotBlank String guardianName,
        @NotBlank String guardianPhone,
        @NotNull PatientStatus status
    ) {}

    public record PatientResponse(
        UUID id,
        String name,
        String email,
        String phone,
        String numberDocument,
        String typeDocument,
        String guardianName,
        String guardianPhone,
        PatientStatus status,
        Instant createdAt,
        Instant updatedAt
    ) {}


    
}
