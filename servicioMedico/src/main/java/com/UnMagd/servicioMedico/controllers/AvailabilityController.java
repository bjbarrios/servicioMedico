package com.UnMagd.servicioMedico.controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.UnMagd.servicioMedico.dtos.AvailabilityDto.AvailabilitySlotResponse;
import com.UnMagd.servicioMedico.service.serviceInterface.AvailabityService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/availability/doctors/{doctorId}")
@RequiredArgsConstructor
@Validated
public class AvailabilityController {
     private final AvailabityService availabilityService;

    @GetMapping
    public ResponseEntity<List<AvailabilitySlotResponse>> get(
            @PathVariable("doctorId") UUID doctorId,
            @RequestParam("day") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate day,
            @RequestParam("appointmentTypeId") UUID appointmentTypeId
    ) {
        List<AvailabilitySlotResponse> availableSlots = availabilityService.getAvailableSlots(doctorId, day, appointmentTypeId);
        return ResponseEntity.ok(availableSlots);
    }
}
