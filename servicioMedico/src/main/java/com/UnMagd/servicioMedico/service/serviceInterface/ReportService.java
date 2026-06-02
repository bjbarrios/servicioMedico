package com.UnMagd.servicioMedico.service.serviceInterface;

import java.time.Instant;
import java.util.List;

import com.UnMagd.servicioMedico.dtos.ReportDtos.DoctorReportResponse;
import com.UnMagd.servicioMedico.dtos.ReportDtos.OfficeOccupationResponse;
import com.UnMagd.servicioMedico.dtos.ReportDtos.SpecialtyCancelationResponse;
import com.UnMagd.servicioMedico.dtos.ReportDtos.NoShowPatientResponse;

public interface ReportService {
    List<OfficeOccupationResponse> getOfficeOccupancy(Instant startDate, Instant endDate);
    List<DoctorReportResponse> getDoctorProductivity();
    List<NoShowPatientResponse> getNoShowPatients(Instant startDate, Instant endDate);
    List<SpecialtyCancelationResponse> getSpecialtyCancellations();
}
