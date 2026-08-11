package com.faifly.demo.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class VisitResponseDto {

    private LocalDateTime start;

    private LocalDateTime end;

    private String patientFullName;

    private String doctorFullName;
}
