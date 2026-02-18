package org.example.deliverytask.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalTime;
@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Shift implements Serializable {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private   Long id;

    // ✅ Association obligatoire (sinon erreurs)
    @ManyToOne
    StaffProfile staff;

    @Enumerated(EnumType.STRING)
   private DayOfWeek dayOfWeek;

   private LocalTime startTime;

   private LocalTime endTime;

    private Boolean active = true;
}
