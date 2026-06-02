package com.UnMagd.servicioMedico.tools;

import java.util.UUID;

public interface DoctorCompletedAppointmentProjection {
    UUID getDoctorId();
    String getName();
    Long getCompletedAppointments();
}
