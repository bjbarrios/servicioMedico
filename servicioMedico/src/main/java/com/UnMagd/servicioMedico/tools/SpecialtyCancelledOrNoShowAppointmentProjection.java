package com.UnMagd.servicioMedico.tools;

import java.util.UUID;

public interface SpecialtyCancelledOrNoShowAppointmentProjection {
    UUID getSpecialtyId();
    String getTitle();
    Long getCancelledOrNoShowAppointment();
}
