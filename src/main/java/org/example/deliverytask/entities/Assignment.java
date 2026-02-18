package org.example.deliverytask.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.time.LocalDate;

@Entity

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)


public class Assignment implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ Association obligatoire (sinon erreur)
    @ManyToOne
    StaffProfile staff;
    private Long patientId;

    private LocalDate startDate;
    private LocalDate endDate;

    Boolean active = true; // optionnel (si tu veux soft delete)

}
