package com.UnMagd.servicioMedico.service.serviceInterface;

import java.time.DayOfWeek;
import java.util.List;
import java.util.UUID;

import com.UnMagd.servicioMedico.dtos.DoctorScheduleDtos.CreateDoctorScheduleRequest;
import com.UnMagd.servicioMedico.dtos.DoctorScheduleDtos.DoctorScheduleResponse;

public interface DoctorScheduleService {
    DoctorScheduleResponse create(CreateDoctorScheduleRequest request, UUID doctorId);
    List<DoctorScheduleResponse> listAll();
    List<DoctorScheduleResponse> listByDoctor(UUID doctorId, DayOfWeek dayOfWeek);
}
