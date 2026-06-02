package com.UnMagd.servicioMedico.service.serviceInterface;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.UnMagd.servicioMedico.dtos.DoctorDtos.CreateDoctorRequest;
import com.UnMagd.servicioMedico.dtos.DoctorDtos.DoctorResponse;
import com.UnMagd.servicioMedico.dtos.DoctorDtos.UpdateDoctorRequest;
import com.UnMagd.servicioMedico.dtos.DoctorDtos.PatchDoctorRequest;

public interface DoctorService {
    DoctorResponse create(CreateDoctorRequest request);
    DoctorResponse patch(PatchDoctorRequest request, UUID doctorId);
    DoctorResponse update(UpdateDoctorRequest request, UUID doctorId);
    DoctorResponse get(UUID doctorId);
    Page<DoctorResponse> list(Pageable pageable);
}
