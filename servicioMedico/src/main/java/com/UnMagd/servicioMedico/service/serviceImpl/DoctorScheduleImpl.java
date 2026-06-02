package com.UnMagd.servicioMedico.service.serviceImpl;

import java.time.DayOfWeek;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.UnMagd.servicioMedico.dtos.DoctorScheduleDtos.CreateDoctorScheduleRequest;
import com.UnMagd.servicioMedico.dtos.DoctorScheduleDtos.DoctorScheduleResponse;
import com.UnMagd.servicioMedico.entities.Doctor;
import com.UnMagd.servicioMedico.entities.DoctorSchedule;
import com.UnMagd.servicioMedico.exceptions.ConflictException;
import com.UnMagd.servicioMedico.exceptions.ResourceNotFoundException;
import com.UnMagd.servicioMedico.exceptions.ValidationException;
import com.UnMagd.servicioMedico.mappers.DoctorScheduleMapper;
import com.UnMagd.servicioMedico.repositories.DoctorRepository;
import com.UnMagd.servicioMedico.repositories.DoctorScheduleRepository;
import com.UnMagd.servicioMedico.service.serviceInterface.DoctorScheduleService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DoctorScheduleImpl implements DoctorScheduleService {
    private final DoctorScheduleRepository doctorScheduleRepository;

    private final DoctorRepository doctorRepository;

    @Override
    public DoctorScheduleResponse create(CreateDoctorScheduleRequest request, UUID doctorId) {

        Doctor doctor = doctorRepository.findById(doctorId)
            .orElseThrow(() -> new ResourceNotFoundException("Doctor not found")); 
            
        if(!request.startAt().isBefore(request.endAt())){
            throw new ValidationException("Invalid time range");
        }

        if(doctorScheduleRepository.existsOverlappingSchedule(
            doctor.getId(), request.dayOfWeek(), request.startAt(), request.endAt())){
                throw new ConflictException("An overlapping schedule already exists for this doctor on the selected day");
        }

        DoctorSchedule schedule = DoctorScheduleMapper.toEntity(request, doctor);

        DoctorSchedule saved = doctorScheduleRepository.save(schedule);

        return DoctorScheduleMapper.toResponse(saved);
    }

    @Override
    public List<DoctorScheduleResponse> listAll() {
        return doctorScheduleRepository.findAll()
            .stream()
            .map(DoctorScheduleMapper::toResponse)
            .toList();
    }

    @Override
    public List<DoctorScheduleResponse> listByDoctor(UUID doctorId, DayOfWeek dayOfWeek) {

        Doctor doctor = doctorRepository.findById(doctorId)
            .orElseThrow(() -> new ResourceNotFoundException("DoctorNotFound")); 

        return doctorScheduleRepository.findByDoctorIdAndDayOfWeek(doctor.getId(), dayOfWeek)
            .stream()
            .map(DoctorScheduleMapper::toResponse)
            .toList();
    }

}
