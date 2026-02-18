package org.example.deliverytask.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class RouteStop implements Serializable {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    Route route;

    @Column(nullable = false)
    Long patientId;

    @Column(nullable = false)
    Integer stopOrder;

    @Enumerated(EnumType.STRING)
    StopStatus status = StopStatus.PENDING;

    LocalDateTime deliveredAt;

    @Column(length = 200)
    String notes;
}
