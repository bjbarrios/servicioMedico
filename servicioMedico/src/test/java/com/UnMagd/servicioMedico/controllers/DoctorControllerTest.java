package com.UnMagd.servicioMedico.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.Mockito.when;
import org.springframework.http.MediaType;

import com.UnMagd.servicioMedico.dtos.DoctorDtos.CreateDoctorRequest;
import com.UnMagd.servicioMedico.dtos.DoctorDtos.DoctorResponse;
import com.UnMagd.servicioMedico.dtos.DoctorProfileDtos.CreateDoctorProfileRequest;
import com.UnMagd.servicioMedico.dtos.DoctorProfileDtos.DoctorProfileResponse;
import com.UnMagd.servicioMedico.service.serviceInterface.DoctorService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(DoctorController.class)
public class DoctorControllerTest {
    @Autowired private MockMvc mockMvc;

    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private DoctorService doctorService;

    @Test
    void shouldCreateDoctorAndReturn201() throws Exception{

        CreateDoctorProfileRequest profileRequest = new CreateDoctorProfileRequest("unimag 2020", "1234");

        CreateDoctorRequest request = new CreateDoctorRequest(
            "Omaidel polo", "39400100","Cc","op@gmail.com","313947860", UUID.randomUUID(), profileRequest);
        
        DoctorProfileResponse profileResponse = new DoctorProfileResponse(UUID.randomUUID(), "unimag 2020", "1234");

        DoctorResponse response = new DoctorResponse(
            UUID.randomUUID(), "Omaidel polo","39400100","Cc", "op@gmail.com","313947860", profileResponse, null, null, null);

        when(doctorService.create(any(CreateDoctorRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/doctors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.fullName").value("Omaidel polo"))
                .andExpect(jsonPath("$.email").value("op@gmail.com"));

    }

    @Test
    void shouldReturn400WhenRequestIsInvalid() throws Exception{

        CreateDoctorProfileRequest profileRequest = new CreateDoctorProfileRequest("Unimag 2022", "1234");

        CreateDoctorRequest request = new CreateDoctorRequest(
            "Oscar", "39400100","Cc","os","3135569055", UUID.randomUUID(), profileRequest);
        
        DoctorProfileResponse profileResponse = new DoctorProfileResponse(UUID.randomUUID(), "Unimag 2022", "1234");

        DoctorResponse response = new DoctorResponse(
            UUID.randomUUID(), "Oscar Turizo", "39400100","Cc", "oscar@gmail.com","3135569055", profileResponse, null, null, null);

        when(doctorService.create(any(CreateDoctorRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/doctors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}
