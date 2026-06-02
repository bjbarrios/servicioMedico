package com.UnMagd.servicioMedico.service.serviceImpl;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import com.UnMagd.servicioMedico.dtos.ReportDtos.DoctorReportResponse;
import com.UnMagd.servicioMedico.dtos.ReportDtos.NoShowPatientResponse;
import com.UnMagd.servicioMedico.dtos.ReportDtos.OfficeOccupationResponse;
import com.UnMagd.servicioMedico.dtos.ReportDtos.SpecialtyCancelationResponse;
import com.UnMagd.servicioMedico.repositories.AppointmentRepository;
import com.UnMagd.servicioMedico.service.serviceInterface.ReportService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ReportServiceImpl implements ReportService {
    
    private final AppointmentRepository appointmentRepository;
    
    @Override
    public List<OfficeOccupationResponse> getOfficeOccupancy(Instant startDate, Instant endDate) {
        return appointmentRepository.getOfficeOccupation(startDate, endDate)
            .stream()
            .map(p -> new OfficeOccupationResponse(
                p.getOfficeId(),
                p.getName(),
                p.getLocation(),
                p.getOccupiedInMinutes() != null ? p.getOccupiedInMinutes() : 0L
            ))
            .toList();
    }

    @Override
    public List<DoctorReportResponse> getDoctorProductivity() {
        return appointmentRepository.getDoctorCompletedAppointment()
            .stream()
            .map(p -> new DoctorReportResponse(
                p.getDoctorId(),
                p.getName(),
                p.getCompletedAppointments()
            ))
            .toList();

    }

    @Override
    public List<NoShowPatientResponse> getNoShowPatients(Instant startDate, Instant endDate) {
        return appointmentRepository.getPatientbyAppointmentsNoShow(startDate, endDate)
            .stream()
            .map(p -> new NoShowPatientResponse(
                p.getPatientId(),
                p.getName(),
                p.getNoShowAppointments(),
                p.getLastNoShowDate()
            ))
            .toList();
    }

    @Override
    public List<SpecialtyCancelationResponse> getSpecialtyCancellations() {
        return appointmentRepository.countCancelledOrNoShowAppointmentBySpecialty()
                .stream()   
                .map(p -> new SpecialtyCancelationResponse(
                        p.getSpecialtyId(),
                        p.getTitle(),
                        p.getCancelledOrNoShowAppointment()
                ))
                .toList();
    }

}
