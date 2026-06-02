package com.UnMagd.servicioMedico.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.UnMagd.servicioMedico.dtos.AppointmentTypeDtos.AppointmentTypeResponse;
import com.UnMagd.servicioMedico.dtos.AppointmentTypeDtos.CreateAppointmentTypeRequest;
import com.UnMagd.servicioMedico.service.serviceInterface.AppointmentTypeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/appointment-types")
@RequiredArgsConstructor
@Validated
public class AppointmentTypeController {
    private final AppointmentTypeService appointmentTypeService;

    @PostMapping
    public ResponseEntity<AppointmentTypeResponse> createAppointmentType(
        @Valid @RequestBody CreateAppointmentTypeRequest request){

            AppointmentTypeResponse appointmentTypeCreated = appointmentTypeService.create(request);
            URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(appointmentTypeCreated.id())
                .toUri();
                
            return ResponseEntity.created(location).body(appointmentTypeCreated);
    }

    @GetMapping
    public ResponseEntity<List<AppointmentTypeResponse>> listAllAppointmentTypes(){
        return ResponseEntity.ok(appointmentTypeService.listAll());
    }
}
