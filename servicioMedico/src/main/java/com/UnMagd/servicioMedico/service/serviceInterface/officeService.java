package com.UnMagd.servicioMedico.service.serviceInterface;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.UnMagd.servicioMedico.dtos.OfficeDtos.CreateOfficeRequest;
import com.UnMagd.servicioMedico.dtos.OfficeDtos.OfficeResponse;
import com.UnMagd.servicioMedico.dtos.OfficeDtos.PatchOfficeRequest;
import com.UnMagd.servicioMedico.dtos.OfficeDtos.UpdateOfficeRequest;

public interface OfficeService {
    OfficeResponse create(CreateOfficeRequest request);
    OfficeResponse patch(PatchOfficeRequest request, UUID officeId);
    OfficeResponse update(UpdateOfficeRequest request, UUID officeId);
    OfficeResponse get(UUID officeId);
    Page<OfficeResponse> list(Pageable pageable);
}

