package org.example.deliverytask.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class MealSlot implements Serializable {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
   private Long id;
   private LocalTime time;

    @Enumerated(EnumType.STRING)
   private MealType mealType;

    private Boolean enabled = true;
    private String label;
    @OneToMany(mappedBy = "mealSlot", cascade = CascadeType.ALL)
    private List<DeliveryTask> tasks;

}
