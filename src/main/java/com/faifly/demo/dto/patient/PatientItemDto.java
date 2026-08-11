package com.faifly.demo.dto.patient;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@Getter
@Setter
public class PatientItemDto {
    private String firstName;
    private String lastName;
    private List<PatientVisitDto> lastVisits;
}
