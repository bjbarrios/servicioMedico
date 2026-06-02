package com.UnMagd.servicioMedico.service.serviceImpl;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.UnMagd.servicioMedico.dtos.PatientDtos.CreatePatientRequest;
import com.UnMagd.servicioMedico.dtos.PatientDtos.PatchPatientRequest;
import com.UnMagd.servicioMedico.dtos.PatientDtos.PatientResponse;
import com.UnMagd.servicioMedico.dtos.PatientDtos.UpdatePatientRequest;
import com.UnMagd.servicioMedico.entities.Patient;
import com.UnMagd.servicioMedico.exceptions.ResourceNotFoundException;
import com.UnMagd.servicioMedico.mappers.PatientMapper;
import com.UnMagd.servicioMedico.repositories.PatientRepository;
import com.UnMagd.servicioMedico.service.serviceInterface.PatientService;

import enums.PatientStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;

    @Override
    public PatientResponse create(CreatePatientRequest request) {

        Patient patient = PatientMapper.toEntity(request);
        patient.setStatus(PatientStatus.ACTIVE);

        Patient saved = patientRepository.save(patient);

        return PatientMapper.toResponse(saved);
    }
    
    @Override
    public PatientResponse patch(PatchPatientRequest request, UUID patientId) {
        
        Patient patient = patientRepository.findById(patientId)
            .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        PatientMapper.patch(patient, request);

        patient.setUpdatedAt(Instant.now());
        Patient saved = patientRepository.save(patient);

        return PatientMapper.toResponse(saved);
    }

    @Override
    public PatientResponse update(UpdatePatientRequest request, UUID patientId) {

        Patient patient = patientRepository.findById(patientId)
            .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        PatientMapper.update(patient, request);

        patient.setUpdatedAt(Instant.now());
        Patient saved = patientRepository.save(patient);

        return PatientMapper.toResponse(saved);
    }

    @Override
    public PatientResponse get(UUID patientId) {

        Patient patient = patientRepository.findById(patientId)
            .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        return PatientMapper.toResponse(patient);   
    }

    @Override
    public Page<PatientResponse> list(Pageable pageable) {
        return patientRepository.findAll(pageable).map(PatientMapper::toResponse);
    }
}
