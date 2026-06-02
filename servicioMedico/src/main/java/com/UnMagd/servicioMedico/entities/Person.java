package com.UnMagd.servicioMedico.entities;

import java.time.Instant;

import org.hibernate.annotations.SecondaryRow;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


@MappedSuperclass
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Setter
@Getter
public abstract class Person {
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String typeDocument;
    @Column(nullable = false)
    private String numberDocument;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String phone;
    @Column(nullable = false, name = "created_at") private Instant createdAt;
    @Column(name = "updated_at") private Instant updatedAt;

}
