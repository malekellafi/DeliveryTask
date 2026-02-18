package org.example.deliverytask.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StaffProfileRequestDTO {
    private String fullName;
    private String phone;
    private Boolean active;
}
