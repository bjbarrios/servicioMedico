package com.UnMagd.servicioMedico.dtos;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

public class DoctorProfileDtos {

    public record CreateDoctorProfileRequest(
        @NotBlank String biography,
        @NotBlank String licenseNumber
    ) {}

    public record UpdateDoctorProfileRequest(
        @NotBlank String biography,
        @NotBlank String licenseNumber
    ) {}

    public record PatchDoctorProfileRequest(
        String biography,
        String licenseNumber
    ) {}

    public record DoctorProfileResponse(
        UUID id,
        String biography,
        String licenseNumber
    ) {}

}
