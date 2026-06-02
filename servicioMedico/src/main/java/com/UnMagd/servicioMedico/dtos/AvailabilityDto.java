package com.UnMagd.servicioMedico.dtos;

import java.time.Instant;

public class AvailabilityDto {
     public record AvailabilitySlotResponse(
        Instant startAt,
        Instant endAt
    ){}
}
