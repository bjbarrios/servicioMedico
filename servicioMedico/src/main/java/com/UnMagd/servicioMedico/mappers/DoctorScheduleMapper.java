package com.UnMagd.servicioMedico.mappers;

import com.UnMagd.servicioMedico.dtos.DoctorScheduleDtos.CreateDoctorScheduleRequest;
import com.UnMagd.servicioMedico.dtos.DoctorScheduleDtos.DoctorScheduleResponse;
import com.UnMagd.servicioMedico.entities.Doctor;
import com.UnMagd.servicioMedico.entities.DoctorSchedule;

public class DoctorScheduleMapper {
    public static DoctorSchedule toEntity(CreateDoctorScheduleRequest request, Doctor doctor){
        return DoctorSchedule.builder()
                .dayOfWeek(request.dayOfWeek())
                .startAt(request.startAt())
                .endAt(request.endAt())
                .doctor(doctor)
                .build();
    }

    public static DoctorScheduleResponse toResponse(DoctorSchedule schedule){
        return new DoctorScheduleResponse(
            schedule.getId(),
            schedule.getDayOfWeek(),
            schedule.getStartAt(),
            schedule.getEndAt(),
            DoctorMapper.toResponse(schedule.getDoctor())
        );
    }
}
