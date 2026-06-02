package com.UnMagd.servicioMedico.controllers;

import java.time.Instant;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.UnMagd.servicioMedico.dtos.ReportDtos.DoctorReportResponse;
import com.UnMagd.servicioMedico.dtos.ReportDtos.NoShowPatientResponse;
import com.UnMagd.servicioMedico.dtos.ReportDtos.OfficeOccupationResponse;
import com.UnMagd.servicioMedico.dtos.ReportDtos.SpecialtyCancelationResponse;
import com.UnMagd.servicioMedico.service.serviceInterface.ReportService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@Validated
public class ReportController {
    private final ReportService reportService;

    @GetMapping("/office-occupancy")
    public ResponseEntity<List<OfficeOccupationResponse>> getOfficeOccupancy(
            @RequestParam("startDate") Instant startDate,
            @RequestParam("endDate") Instant endDate
    ) {
        List<OfficeOccupationResponse> report = reportService.getOfficeOccupancy(startDate, endDate);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/doctor-productivity")
    public ResponseEntity<List<DoctorReportResponse>> getDoctorProductivity() {
        List<DoctorReportResponse> report = reportService.getDoctorProductivity();
        return ResponseEntity.ok(report);
    }

    @GetMapping("/no-show-patients")
    public ResponseEntity<List<NoShowPatientResponse>> getNoShowPatients(
            @RequestParam("startDate") Instant startDate,
            @RequestParam("endDate") Instant endDate
    ) {
        List<NoShowPatientResponse> report = reportService.getNoShowPatients(startDate, endDate);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/specialty-cancellations")
    public ResponseEntity<List<SpecialtyCancelationResponse>> getSpecialtyCancellations() {
        List<SpecialtyCancelationResponse> report = reportService.getSpecialtyCancellations();
        return ResponseEntity.ok(report);
    }
}
