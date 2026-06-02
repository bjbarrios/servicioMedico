package com.UnMagd.servicioMedico.tools;

import java.util.UUID;

public interface OfficeOccupancyProjection {
    UUID getOfficeId();
    String getName();
    String getLocation();
    Long getOccupiedInMinutes();
}
