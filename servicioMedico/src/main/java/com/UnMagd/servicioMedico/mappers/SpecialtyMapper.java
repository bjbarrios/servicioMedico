package com.UnMagd.servicioMedico.mappers;

import com.UnMagd.servicioMedico.dtos.SpecialtyDtos.SpecialtyResponse;
import com.UnMagd.servicioMedico.entities.Specialty;
import com.UnMagd.servicioMedico.dtos.SpecialtyDtos.CreateSpecialtyRequest;

public class SpecialtyMapper {
    public static Specialty toEntity(CreateSpecialtyRequest request){
        return Specialty.builder()
                .title(request.title())
                .build();
    }

    public static SpecialtyResponse toResponse(Specialty specialty){
        return new SpecialtyResponse(
            specialty.getId(),
            specialty.getTitle()   
        );
    }
}
