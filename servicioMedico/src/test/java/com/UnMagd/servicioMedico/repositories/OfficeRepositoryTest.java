package com.UnMagd.servicioMedico.repositories;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import static org.assertj.core.api.Assertions.assertThat;

import com.UnMagd.servicioMedico.entities.Office;

import enums.OfficeStatus;

public class OfficeRepositoryTest {
    @Autowired OfficeRepository officeRepository;

    @Test
    void shouldFindById(){

        Office office = Office.builder()
            .name("consultorio general")
            .location("101")
            .status(OfficeStatus.ACTIVE)
            .build();

        officeRepository.save(office);

        Optional<Office> foundOffice = officeRepository.findById(office.getId());

        assertThat(foundOffice.get().getId()).isNotNull();
        assertThat(foundOffice.get().getLocation()).isEqualTo("101");
        assertThat(foundOffice.get().getStatus()).isEqualTo(OfficeStatus.ACTIVE);
        
    }
}
