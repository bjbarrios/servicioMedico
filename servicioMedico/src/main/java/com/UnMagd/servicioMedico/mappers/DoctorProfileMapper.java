package com.UnMagd.servicioMedico.mappers;

import com.UnMagd.servicioMedico.dtos.DoctorProfileDtos.CreateDoctorProfileRequest;
import com.UnMagd.servicioMedico.dtos.DoctorProfileDtos.DoctorProfileResponse;
import com.UnMagd.servicioMedico.dtos.DoctorProfileDtos.PatchDoctorProfileRequest;
import com.UnMagd.servicioMedico.dtos.DoctorProfileDtos.UpdateDoctorProfileRequest;
import com.UnMagd.servicioMedico.entities.DoctorProfile;

public class DoctorProfileMapper {
    public static DoctorProfile toEntity(CreateDoctorProfileRequest request){
        return DoctorProfile.builder()
                .biography(request.biography())
                .licenseNumber(request.licenseNumber())
                .build();
    }

    public static void patch(DoctorProfile profile, PatchDoctorProfileRequest request){

        if(profile.getBiography() != null){
            profile.setBiography(request.biography());
        }

        if(profile.getLicenseNumber() != null){
            profile.setLicenseNumber(request.licenseNumber());
        }

    }

    public static void update(DoctorProfile profile, UpdateDoctorProfileRequest request){

            profile.setBiography(request.biography());
            profile.setLicenseNumber(request.licenseNumber());
    }

    public static DoctorProfileResponse toResponse(DoctorProfile profile){
        return new DoctorProfileResponse(
            profile.getId(),
            profile.getBiography(),
            profile.getLicenseNumber()
        );
    }
}
