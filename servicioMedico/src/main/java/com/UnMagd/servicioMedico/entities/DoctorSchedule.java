package com.UnMagd.servicioMedico.entities;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
@Table(name = "doctor_schedules")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING) @Column(nullable = false,name = "day_of_week") private DayOfWeek dayOfWeek;
    @Column(nullable = false, name="start_at") private LocalTime startAt;
    @Column(nullable = true, name="end_at") private LocalTime endAt;


    @ManyToOne @JoinColumn(name = "doctor_id", nullable = false) private Doctor doctor;
}
