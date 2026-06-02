package com.UnMagd.servicioMedico.service.serviceInterface;

import java.util.List;

import com.UnMagd.servicioMedico.dtos.AppointmentTypeDtos.AppointmentTypeResponse;
import com.UnMagd.servicioMedico.dtos.AppointmentTypeDtos.CreateAppointmentTypeRequest;

public interface AppointmentTypeService {
    AppointmentTypeResponse create(CreateAppointmentTypeRequest request);
    List<AppointmentTypeResponse> listAll();
}
