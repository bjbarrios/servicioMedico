package com.UnMagd.servicioMedico.service.serviceImpl;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.UnMagd.servicioMedico.dtos.DoctorDtos.CreateDoctorRequest;
import com.UnMagd.servicioMedico.dtos.DoctorDtos.DoctorResponse;
import com.UnMagd.servicioMedico.dtos.DoctorDtos.PatchDoctorRequest;
import com.UnMagd.servicioMedico.dtos.DoctorDtos.UpdateDoctorRequest;
import com.UnMagd.servicioMedico.entities.Doctor;
import com.UnMagd.servicioMedico.entities.Specialty;
import com.UnMagd.servicioMedico.exceptions.ResourceNotFoundException;
import com.UnMagd.servicioMedico.mappers.DoctorMapper;
import com.UnMagd.servicioMedico.repositories.DoctorRepository;
import com.UnMagd.servicioMedico.repositories.SpecialtyRepository;
import com.UnMagd.servicioMedico.service.serviceInterface.DoctorService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DoctorServiceImpl implements DoctorService {
    private final DoctorRepository doctorRepository;

    private final SpecialtyRepository specialtyRepository;

    @Override
    public DoctorResponse create(CreateDoctorRequest request) {
        
        Specialty specialty = specialtyRepository.findById(request.specialtyId())
            .orElseThrow(() -> new ResourceNotFoundException("Specialty not found"));

        Doctor doctor = DoctorMapper.toEntity(request, specialty);

        Doctor saved = doctorRepository.save(doctor);

        return DoctorMapper.toResponse(saved);
    }

    @Override
    public DoctorResponse patch(PatchDoctorRequest request, UUID doctorId) {

        Specialty specialty = specialtyRepository.findById(request.specialtyId())
            .orElseThrow(() -> new ResourceNotFoundException("Specialty not found"));

        Doctor doctor = doctorRepository.findById(doctorId)
            .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));
        
        DoctorMapper.patch(doctor, request, specialty);
        doctor.setUpdatedAt(Instant.now());

        Doctor saved = doctorRepository.save(doctor);

        return DoctorMapper.toResponse(saved);
    }

    @Override
    public DoctorResponse update(UpdateDoctorRequest request, UUID doctorId) {
        
        Specialty specialty = specialtyRepository.findById(request.specialtyId())
            .orElseThrow(() -> new ResourceNotFoundException("Specialty not found"));

        Doctor doctor = doctorRepository.findById(doctorId)
            .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));
        
        DoctorMapper.update(doctor, request, specialty);
        doctor.setUpdatedAt(Instant.now());

        Doctor saved = doctorRepository.save(doctor);

        return DoctorMapper.toResponse(saved);
    }

    @Override
    public DoctorResponse get(UUID doctorId) {
        
        Doctor doctor = doctorRepository.findById(doctorId)
            .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        return DoctorMapper.toResponse(doctor);
    }

    @Override
    public Page<DoctorResponse> list(Pageable pageable) {
        return doctorRepository.findAll(pageable).map(DoctorMapper::toResponse);
    }

}
