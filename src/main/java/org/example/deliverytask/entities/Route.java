package org.example.deliverytask.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Route implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   private LocalDate routeDate;

    @ManyToOne
    MealSlot mealSlot;

    @ManyToOne
    StaffProfile staff;

    @Enumerated(EnumType.STRING)
    private RouteStatus status = RouteStatus.PLANNED;

    Boolean active = true;

    String label;


    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL, orphanRemoval = true)
    List<RouteStop> stops = new ArrayList<>();
}



