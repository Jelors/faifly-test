package com.faifly.demo.dto.patient;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class VisitDoctorDto {
    private String firstName;
    private String lastName;
    private Long totalPatients;
}
