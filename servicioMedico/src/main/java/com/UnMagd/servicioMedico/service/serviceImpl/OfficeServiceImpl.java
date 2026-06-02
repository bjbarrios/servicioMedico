package com.UnMagd.servicioMedico.service.serviceImpl;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.UnMagd.servicioMedico.dtos.OfficeDtos.CreateOfficeRequest;
import com.UnMagd.servicioMedico.dtos.OfficeDtos.OfficeResponse;
import com.UnMagd.servicioMedico.dtos.OfficeDtos.PatchOfficeRequest;
import com.UnMagd.servicioMedico.dtos.OfficeDtos.UpdateOfficeRequest;
import com.UnMagd.servicioMedico.entities.Office;
import com.UnMagd.servicioMedico.exceptions.ResourceNotFoundException;
import com.UnMagd.servicioMedico.mappers.OfficeMapper;
import com.UnMagd.servicioMedico.repositories.OfficeRepository;
import com.UnMagd.servicioMedico.service.serviceInterface.OfficeService;

import enums.OfficeStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class OfficeServiceImpl implements OfficeService {
    private final OfficeRepository officeRepository;
    
    @Override
    public OfficeResponse create(CreateOfficeRequest request) {
        
        Office office = OfficeMapper.toEntity(request);
        office.setStatus(OfficeStatus.ACTIVE);

        Office saved = officeRepository.save(office);

        return OfficeMapper.toResponse(saved);
    }

    @Override
    public OfficeResponse patch(PatchOfficeRequest request, UUID officeId) {

        Office office = officeRepository.findById(officeId)
            .orElseThrow(() -> new ResourceNotFoundException("Office not found"));

        OfficeMapper.patch(office, request);

        office.setUpdatedAt(Instant.now());
        Office saved = officeRepository.save(office);

        return OfficeMapper.toResponse(saved);
    }

    @Override
    public OfficeResponse update(UpdateOfficeRequest request, UUID officeId) {

        Office office = officeRepository.findById(officeId)
            .orElseThrow(() -> new ResourceNotFoundException("Office not found"));

        OfficeMapper.update(office, request);

        office.setUpdatedAt(Instant.now());
        Office saved = officeRepository.save(office);

        return OfficeMapper.toResponse(saved);
    }

    @Override
    public OfficeResponse get(UUID officeId) {

        Office office = officeRepository.findById(officeId)
            .orElseThrow(() -> new ResourceNotFoundException("Office  not found"));

        return OfficeMapper.toResponse(office);
    }

    @Override
    public Page<OfficeResponse> list(Pageable pageable) {
        return officeRepository.findAll(pageable).map(OfficeMapper::toResponse);
    }

}
