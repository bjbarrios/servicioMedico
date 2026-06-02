package com.UnMagd.servicioMedico.mappers;

import com.UnMagd.servicioMedico.dtos.AppointmentTypeDtos.AppointmentTypeResponse;
import com.UnMagd.servicioMedico.dtos.AppointmentTypeDtos.CreateAppointmentTypeRequest;
import com.UnMagd.servicioMedico.entities.AppointmentType;

public class AppointmentTypeMapper {
    public static AppointmentType toEntity(CreateAppointmentTypeRequest request){
        return AppointmentType.builder()
                .name(request.name())
                .description(request.description())
                .durationInMinutes(request.durationInMinutes())
                .build();
    }

    public static AppointmentTypeResponse toResponse(AppointmentType appointmentType){
        return new AppointmentTypeResponse(
            appointmentType.getId(),
            appointmentType.getName(),
            appointmentType.getDescription(),
            appointmentType.getDurationInMinutes()
        );
    }
}
