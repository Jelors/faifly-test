package com.faifly.demo.service;

import com.faifly.demo.dto.CreateVisitRequestDto;
import com.faifly.demo.dto.VisitResponseDto;
import com.faifly.demo.mapper.VisitMapper;
import com.faifly.demo.models.Doctor;
import com.faifly.demo.models.Patient;
import com.faifly.demo.models.Visit;
import com.faifly.demo.repository.DoctorRepository;
import com.faifly.demo.repository.PatientRepository;
import com.faifly.demo.repository.VisitRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VisitServiceImpl implements VisitService {

    private final VisitRepository visitRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final VisitMapper visitMapper;

    @Override
    @Transactional
    public VisitResponseDto scheduleVisit(CreateVisitRequestDto visitRequestDto) {
        if (visitRequestDto.getStart().isAfter(visitRequestDto.getEnd())
                || visitRequestDto.getStart().isEqual(visitRequestDto.getEnd())
        ) {
            throw new IllegalArgumentException("The visit start time must be before the end time.");
        }

        boolean hasOverlap = visitRepository.existsOverlappingVisit(
                Long.valueOf(visitRequestDto.getDoctorId()),
                visitRequestDto.getStart(),
                visitRequestDto.getEnd()
        );

        if (hasOverlap) {
            throw new IllegalStateException("The doctor already has an appointment scheduled for this time.");
        }

        Doctor doctor = doctorRepository.findById(Long.valueOf(visitRequestDto.getDoctorId()))
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found!"));

        Patient patient = patientRepository.findById(Long.valueOf(visitRequestDto.getPatientId()))
                .orElseThrow(() -> new IllegalArgumentException("Patient not found!"));

        Visit visit = visitMapper.toModel(visitRequestDto);

        visit.setDoctor(doctor);
        visit.setPatient(patient);

        visit = visitRepository.save(visit);
        return visitMapper.toDto(visit);
    }
}
