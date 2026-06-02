package com.UnMagd.servicioMedico.mappers;

import com.UnMagd.servicioMedico.dtos.PatientDtos.CreatePatientRequest;
import com.UnMagd.servicioMedico.dtos.PatientDtos.PatchPatientRequest;
import com.UnMagd.servicioMedico.dtos.PatientDtos.PatientResponse;
import com.UnMagd.servicioMedico.dtos.PatientDtos.UpdatePatientRequest;
import com.UnMagd.servicioMedico.entities.Patient;
import enums.PatientStatus;

public class PatientMapper {
    public static Patient toEntity(CreatePatientRequest request){
        return Patient.builder()
                .name(request.name())
                .phone(request.phone())
                .email(request.email())
                .status(PatientStatus.ACTIVE)
                .numberDocument(request.numberDocument())
                .typeDocument(request.typeDocument())
                .guardianName(request.guardianName())
                .guardianPhone(request.guardianPhone())
                .build();                                
    }

    public static void patch(Patient patient, PatchPatientRequest request){

        if(request.name() != null){
            patient.setName(request.name());
        }

        if(request.phone() != null){
            patient.setPhone(request.phone());
        }

        if(request.email() != null){
            patient.setEmail(request.email());
        }

        if(request.status() != null){
            patient.setStatus(request.status());
        }

        if(request.numberDocument() != null){
            patient.setNumberDocument(request.numberDocument());
        }

        if(request.typeDocument() != null){
            patient.setTypeDocument(request.typeDocument());
        }

        if(request.guardianName() != null){
            patient.setGuardianName(request.guardianName());
        }

        if(request.guardianPhone() != null){
            patient.setGuardianPhone(request.guardianPhone());
        }

    }

    public static void update(Patient patient, UpdatePatientRequest request){
        patient.setName(request.name());
        patient.setPhone(request.phone());
        patient.setEmail(request.email());
        patient.setStatus(request.status());
        patient.setNumberDocument(request.numberDocument());
        patient.setTypeDocument(request.typeDocument());
        patient.setGuardianName(request.guardianName());
        patient.setGuardianPhone(request.guardianPhone());
        patient.setStatus(request.status());
    }

    public static PatientResponse toResponse(Patient patient){
        return new PatientResponse(
            patient.getId(),
            patient.getName(),
            patient.getEmail(),
            patient.getPhone(),
            patient.getNumberDocument(),
            patient.getTypeDocument(),
            patient.getGuardianName(),
            patient.getGuardianPhone(),
            patient.getStatus(),
            patient.getCreatedAt(),
            patient.getUpdatedAt()
        );
    }
}
