package com.UnMagd.servicioMedico.tools;

import java.time.Instant;
import java.util.UUID;

public interface PatientNoShowAppointmentProjection {
    UUID getPatientId();
    String getName();
    Long getNoShowAppointments();
    Instant getLastNoShowDate();
}
