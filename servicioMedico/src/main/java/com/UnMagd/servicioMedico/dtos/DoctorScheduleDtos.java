package com.UnMagd.servicioMedico.dtos;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalTime;
import java.util.UUID;

import com.UnMagd.servicioMedico.dtos.DoctorDtos.DoctorResponse;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DoctorScheduleDtos {

    public record CreateDoctorScheduleRequest(
        @NotBlank DayOfWeek dayOfWeek,
        @NotNull LocalTime startAt,
        @NotNull LocalTime endAt
    ) {}

    public record DoctorScheduleResponse(
        UUID id,
        DayOfWeek dayOfWeek,
        LocalTime startAt,
        LocalTime endAt,
        DoctorResponse doctor
    ) {}
}
