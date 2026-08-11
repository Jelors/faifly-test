package com.faifly.demo.dto.patient;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@Getter
@Setter
public class PatientsPageResponseDto {
    private List<PatientItemDto> data;
    private Long count;
}
