package com.UnMagd.servicioMedico.dtos;

import java.time.Instant;
import java.util.UUID;

import com.UnMagd.servicioMedico.dtos.DoctorProfileDtos.DoctorProfileResponse;
import com.UnMagd.servicioMedico.dtos.DoctorProfileDtos.PatchDoctorProfileRequest;
import com.UnMagd.servicioMedico.dtos.DoctorProfileDtos.UpdateDoctorProfileRequest;
import com.UnMagd.servicioMedico.dtos.SpecialtyDtos.SpecialtyResponse;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;




public class DoctorDtos {
    public record CreateDoctorRequest(
        @NotBlank String name,
        @NotBlank String numberDocument,
        @NotBlank String typeDocument,
        @Email @NotBlank String email,
        @NotBlank String phone,
        @NotNull UUID specialtyId,
        @Valid DoctorProfileDtos.CreateDoctorProfileRequest profile
    ){}

    public record PatchDoctorRequest(
        String name,
        String email,
        String phone,
        String numberDocument,
        String typeDocument,
        UUID specialtyId,
        PatchDoctorProfileRequest profile
    ){}

    public record UpdateDoctorRequest(
        @NotBlank String name,
        @Email @NotBlank String email,
        @NotBlank String phone,
        @NotBlank String numberDocument,
        @NotBlank String typeDocument,
        @NotNull UUID specialtyId,
        @Valid UpdateDoctorProfileRequest profile
    ){}

    public record DoctorResponse(
        UUID id,
        String name,
        String numberDocument,
        String typeDocument,
        String email,
        String phone,
        DoctorProfileResponse profile,
        Instant createdAt,
        Instant updatedAt,
        SpecialtyResponse specialty
    ){}

}
