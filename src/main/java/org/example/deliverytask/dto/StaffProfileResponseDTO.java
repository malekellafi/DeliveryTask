package org.example.deliverytask.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StaffProfileResponseDTO {
    private Long id;
    private String fullName;
    private String phone;
    private Boolean active;
}
