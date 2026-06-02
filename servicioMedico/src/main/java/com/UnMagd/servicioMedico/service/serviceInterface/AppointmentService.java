package com.UnMagd.servicioMedico.service.serviceInterface;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.UnMagd.servicioMedico.dtos.AppointmentDtos.AppointmentCancelRequest;
import com.UnMagd.servicioMedico.dtos.AppointmentDtos.AppointmentCompleteRequest;
import com.UnMagd.servicioMedico.dtos.AppointmentDtos.AppointmentResponse;
import com.UnMagd.servicioMedico.dtos.AppointmentDtos.CreateAppointmentRequest;

public interface AppointmentService {
     AppointmentResponse create(CreateAppointmentRequest request);
    AppointmentResponse confirm(UUID appointmentId);
    AppointmentResponse cancel(UUID appointmentId, AppointmentCancelRequest reasonRequest);
    AppointmentResponse complete(UUID appointmentId, AppointmentCompleteRequest administrativeNoteRequest);
    AppointmentResponse markNoShow(UUID appointmentId);
    AppointmentResponse get(UUID appointmentId);
    Page<AppointmentResponse> list(Pageable pageable);
}
