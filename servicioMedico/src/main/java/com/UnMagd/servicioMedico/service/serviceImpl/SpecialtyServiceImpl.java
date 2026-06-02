package com.UnMagd.servicioMedico.service.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.UnMagd.servicioMedico.dtos.SpecialtyDtos.CreateSpecialtyRequest;
import com.UnMagd.servicioMedico.dtos.SpecialtyDtos.SpecialtyResponse;
import com.UnMagd.servicioMedico.entities.Specialty;
import com.UnMagd.servicioMedico.mappers.SpecialtyMapper;
import com.UnMagd.servicioMedico.repositories.SpecialtyRepository;
import com.UnMagd.servicioMedico.service.serviceInterface.SpecialtyService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class SpecialtyServiceImpl implements SpecialtyService {
    private final SpecialtyRepository specialtyRepository;

    @Override
    public SpecialtyResponse create(CreateSpecialtyRequest request) {

        Specialty specialty = SpecialtyMapper.toEntity(request);

        Specialty saved = specialtyRepository.save(specialty);
        
        return SpecialtyMapper.toResponse(saved);
    }

    @Override
    public List<SpecialtyResponse> listAll() {

        return specialtyRepository.findAll()
            .stream()
            .map(SpecialtyMapper::toResponse)
            .toList();
    }


   
}
