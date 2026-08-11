package com.faifly.demo.service;

import com.faifly.demo.dto.patient.PatientsPageResponseDto;

import java.util.List;

public interface PatientService {
    PatientsPageResponseDto getPatients(int page, int size, String search, List<Long> doctorIds);
}
