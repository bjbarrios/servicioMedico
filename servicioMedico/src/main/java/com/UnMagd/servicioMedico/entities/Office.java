package com.UnMagd.servicioMedico.entities;


import java.time.Instant;
import java.util.List;
import java.util.UUID;

import enums.OfficeStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "offices")
public class Office {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String location;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private OfficeStatus status;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;
    @Column(nullable = true)
    private Instant updatedAt;

    @OneToMany(mappedBy = "office")
    private List<Appointment> appointments;

}
