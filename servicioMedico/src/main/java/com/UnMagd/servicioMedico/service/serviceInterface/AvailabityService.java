package com.UnMagd.servicioMedico.service.serviceInterface;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.UnMagd.servicioMedico.dtos.AvailabilityDto.AvailabilitySlotResponse;

public interface AvailabityService {
    List<AvailabilitySlotResponse> getAvailableSlots(UUID doctorId, LocalDate date, UUID appointmentTypeId);
}
