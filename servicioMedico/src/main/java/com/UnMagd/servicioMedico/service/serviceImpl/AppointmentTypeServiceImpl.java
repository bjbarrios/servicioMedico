package com.UnMagd.servicioMedico.service.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.UnMagd.servicioMedico.dtos.AppointmentTypeDtos.AppointmentTypeResponse;
import com.UnMagd.servicioMedico.dtos.AppointmentTypeDtos.CreateAppointmentTypeRequest;
import com.UnMagd.servicioMedico.entities.AppointmentType;
import com.UnMagd.servicioMedico.mappers.AppointmentTypeMapper;
import com.UnMagd.servicioMedico.repositories.AppointmentTypeRepository;
import com.UnMagd.servicioMedico.service.serviceInterface.AppointmentTypeService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentTypeServiceImpl implements AppointmentTypeService {
    
     private final AppointmentTypeRepository appointmentTypeRepository;

    @Override
    public AppointmentTypeResponse create(CreateAppointmentTypeRequest request) {

        AppointmentType appointmentType = AppointmentTypeMapper.toEntity(request);
        
        AppointmentType saved = appointmentTypeRepository.save(appointmentType);

        return AppointmentTypeMapper.toResponse(saved);
    }

    @Override
    public List<AppointmentTypeResponse> listAll() {
        return appointmentTypeRepository.findAll()
            .stream()
            .map(AppointmentTypeMapper::toResponse)
            .toList();
    }

}
