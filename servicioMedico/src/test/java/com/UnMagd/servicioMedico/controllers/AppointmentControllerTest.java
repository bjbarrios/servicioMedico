package com.UnMagd.servicioMedico.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.http.MediaType;

import com.UnMagd.servicioMedico.dtos.AppointmentDtos.CreateAppointmentRequest;
import com.UnMagd.servicioMedico.exceptions.ConflictException;
import com.UnMagd.servicioMedico.exceptions.ResourceNotFoundException;
import com.UnMagd.servicioMedico.service.serviceInterface.AppointmentService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(AppointmentController.class)
public class AppointmentControllerTest {
    @Autowired private MockMvc mockMvc;

    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private AppointmentService appointmentService;

    @Test
    void shouldReturn404WhenAppointmentNotFound() throws Exception {
        
        UUID appointmentId = UUID.randomUUID();

        when(appointmentService.get(appointmentId)).thenThrow(new ResourceNotFoundException("Appointment not found"));

        mockMvc.perform(get("/api/appointments/" + appointmentId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn409WhenScheduleConflict() throws Exception {
        
        CreateAppointmentRequest request = new CreateAppointmentRequest(
                Instant.now(), UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID());

        when(appointmentService.create(any(CreateAppointmentRequest.class)))
                .thenThrow(new ConflictException("The doctor does not work on the chosen day"));

        mockMvc.perform(post("/api/appointments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isConflict());
    }
}
