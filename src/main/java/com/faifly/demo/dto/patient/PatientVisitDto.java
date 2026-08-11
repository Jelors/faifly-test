package com.faifly.demo.dto.patient;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
public class PatientVisitDto {
    private LocalDateTime start;
    private LocalDateTime end;
    private VisitDoctorDto doctor;
}
