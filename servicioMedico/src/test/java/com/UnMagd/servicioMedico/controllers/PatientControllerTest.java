package com.UnMagd.servicioMedico.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.http.MediaType;


import com.UnMagd.servicioMedico.dtos.PatientDtos.PatientResponse;
import com.UnMagd.servicioMedico.dtos.PatientDtos.UpdatePatientRequest;
import com.UnMagd.servicioMedico.service.serviceInterface.PatientService;
import com.fasterxml.jackson.databind.ObjectMapper;

import enums.PatientStatus;

@WebMvcTest(PatientController.class)
public class PatientControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PatientService patientService;

    @Test
    void shouldUpdatePatientAndReturn200() throws Exception {
        
        UUID patientId = UUID.randomUUID();

        UpdatePatientRequest request = new UpdatePatientRequest(
                "Omaidel polo",
                "Op@gmail.com", 
                "3001234567", 
                "39400100",
                "Cc", 
                "Sara polo",
                "313947625",
                PatientStatus.ACTIVE
        );

        PatientResponse response = new PatientResponse(
                patientId, 
                "Omaidel polo",
                "op@gmail.com", 
                "3001234567", 
                "39400100",
                "Cc",
                "Sara polo",
                "313947625", 
                PatientStatus.ACTIVE,
                null,
                null
        );

        when(patientService.update(any(UpdatePatientRequest.class), eq(patientId)))
                .thenReturn(response);

        mockMvc.perform(put("/api/patients/{id}", patientId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Oscar Turizo"))
                .andExpect(jsonPath("$.email").value("oscar@gmail.com"));
    }
}
