package com.UnMagd.servicioMedico.service.serviceInterface;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.UnMagd.servicioMedico.dtos.PatientDtos.CreatePatientRequest;
import com.UnMagd.servicioMedico.dtos.PatientDtos.PatchPatientRequest;
import com.UnMagd.servicioMedico.dtos.PatientDtos.PatientResponse;
import com.UnMagd.servicioMedico.dtos.PatientDtos.UpdatePatientRequest;

public interface PatientService {
    PatientResponse create(CreatePatientRequest request);
    PatientResponse patch(PatchPatientRequest request, UUID patientId);
    PatientResponse update(UpdatePatientRequest request, UUID patientId);
    PatientResponse get(UUID patientId);
    Page<PatientResponse> list(Pageable pageable);
}
