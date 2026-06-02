package com.UnMagd.servicioMedico.entities;

import java.util.List;
import java.util.UUID;

import enums.DoctorStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "doctors")
@AllArgsConstructor
@Setter
@Getter 
@NoArgsConstructor
@SuperBuilder
public class Doctor extends Person {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;    

    @Enumerated(EnumType.STRING) @Column(nullable = false) private DoctorStatus status;


    @OneToMany(mappedBy = "doctor")
    private List<DoctorSchedule> doctorSchedules;

    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments;

    @ManyToOne @JoinColumn(name = "specialty_id", nullable = false) private Specialty specialty;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "doctor_profile_id", referencedColumnName = "id")
    private DoctorProfile doctorProfile;
}
