package org.example.deliverytask.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RouteStopRequestDTO {

    private Long patientId;
    private Integer stopOrder;
    private String notes;
}
