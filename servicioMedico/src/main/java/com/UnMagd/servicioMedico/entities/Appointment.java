package com.UnMagd.servicioMedico.entities;

import java.time.Instant;
import java.util.UUID;

import enums.AppointmentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "appoiments")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, name = "start_at")
    private Instant startAt;
    @Column(name = "end_at", nullable = true)
    private Instant endAt;
    @Column(nullable = true)
    private String reason;
    @Column(nullable = true) private String notes;
    @Column(nullable = false, name = "created_at") private Instant createdAt;
    @Column(name = "updated_at") private Instant updatedAt;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private AppointmentStatus status;
    
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "office_id")
    private Office office;

    @ManyToOne
    @JoinColumn(name = "appointment_type_id")
    private AppointmentType appointmentType;
}

