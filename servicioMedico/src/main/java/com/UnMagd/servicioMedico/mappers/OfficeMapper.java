package com.UnMagd.servicioMedico.mappers;

import com.UnMagd.servicioMedico.dtos.OfficeDtos.CreateOfficeRequest;
import com.UnMagd.servicioMedico.dtos.OfficeDtos.OfficeResponse;
import com.UnMagd.servicioMedico.dtos.OfficeDtos.PatchOfficeRequest;
import com.UnMagd.servicioMedico.dtos.OfficeDtos.UpdateOfficeRequest;
import com.UnMagd.servicioMedico.entities.Office;

import enums.OfficeStatus;

public class OfficeMapper {
    public static Office toEntity(CreateOfficeRequest request){
        return Office.builder()
                .location(request.location())
                .status(OfficeStatus.ACTIVE)
                .build();
    }

    public static void patch(Office office, PatchOfficeRequest request){
        if(request.location() != null){
            office.setLocation(request.location());
        }

        if(request.status() != null){
            office.setStatus(request.status());
        }
    }

    public static void update(Office office, UpdateOfficeRequest request){
        office.setLocation(request.location());
        office.setStatus(request.status());
    }

    public static OfficeResponse toResponse(Office office){
        return new OfficeResponse(
            office.getId(),
            office.getName(),
            office.getLocation(),
            office.getStatus(),
            office.getCreatedAt(),
            office.getUpdatedAt()
        );
    }
}
