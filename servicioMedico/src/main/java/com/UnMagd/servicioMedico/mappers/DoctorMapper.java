package com.UnMagd.servicioMedico.mappers;

import com.UnMagd.servicioMedico.dtos.DoctorDtos.CreateDoctorRequest;
import com.UnMagd.servicioMedico.dtos.DoctorDtos.DoctorResponse;
import com.UnMagd.servicioMedico.dtos.DoctorDtos.PatchDoctorRequest;
import com.UnMagd.servicioMedico.dtos.DoctorDtos.UpdateDoctorRequest;
import com.UnMagd.servicioMedico.entities.Doctor;
import com.UnMagd.servicioMedico.entities.DoctorProfile;
import com.UnMagd.servicioMedico.entities.Specialty;

public class DoctorMapper {
    public static Doctor toEntity(CreateDoctorRequest request, Specialty specialty){
        DoctorProfile profile = null;

        if(request.profile() != null){
            profile = DoctorProfileMapper.toEntity(request.profile());
        }

        return Doctor.builder()
                .name(request.name())
                .numberDocument(request.numberDocument())
                .typeDocument(request.typeDocument())
                .email(request.email())
                .phone(request.phone())
                .specialty(specialty)
                .doctorProfile(profile)
                .build();
    }

    public static void patch(Doctor doctor, PatchDoctorRequest request, Specialty specialty){

        if(request.name() != null){
            doctor.setName(request.name());
        }

        if(request.email() != null){
            doctor.setEmail(request.email());
        }

        if(request.phone() != null){
            doctor.setPhone(request.phone());
        }

        if(request.numberDocument() != null){
            doctor.setNumberDocument(request.numberDocument());
        }

        if(request.typeDocument() != null){
            doctor.setTypeDocument(request.typeDocument());
        }
       
        if(specialty != null){
            doctor.setSpecialty(specialty);
        }

        if(request.profile() != null){
            if(doctor.getDoctorProfile() == null){
                DoctorProfile newProfile = new DoctorProfile();
                DoctorProfileMapper.patch(newProfile, request.profile());
                doctor.setDoctorProfile(newProfile);
            } else {
                DoctorProfileMapper.patch(doctor.getDoctorProfile(), request.profile());
            }
        }
    }

    public static void update(Doctor doctor, UpdateDoctorRequest request, Specialty specialty){
        doctor.setName(request.name());
        doctor.setEmail(request.email());
        doctor.setPhone(request.phone());
        doctor.setNumberDocument(request.numberDocument());
        doctor.setTypeDocument(request.typeDocument());
        doctor.setSpecialty(specialty);
        if (doctor.getDoctorProfile() == null) {
            doctor.setDoctorProfile(new DoctorProfile());
        }
        DoctorProfileMapper.update(doctor.getDoctorProfile(), request.profile());
    }

    public static DoctorResponse toResponse(Doctor doctor){
        return new DoctorResponse(
            doctor.getId(), 
            doctor.getName(),
            doctor.getNumberDocument(),
            doctor.getTypeDocument(), 
            doctor.getEmail(),
            doctor.getPhone(), 
            DoctorProfileMapper.toResponse(doctor.getDoctorProfile()), 
            doctor.getCreatedAt(), 
            doctor.getUpdatedAt(), 
            SpecialtyMapper.toResponse(doctor.getSpecialty())
        );
    }
}
