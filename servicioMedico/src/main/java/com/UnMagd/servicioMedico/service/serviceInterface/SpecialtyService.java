package com.UnMagd.servicioMedico.service.serviceInterface;

import java.util.List;

import com.UnMagd.servicioMedico.dtos.SpecialtyDtos.CreateSpecialtyRequest;
import com.UnMagd.servicioMedico.dtos.SpecialtyDtos.SpecialtyResponse;

public interface SpecialtyService {
    SpecialtyResponse create(CreateSpecialtyRequest request);
    List<SpecialtyResponse> listAll();
}
