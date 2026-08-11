package com.faifly.demo.service;

import com.faifly.demo.dto.patient.PatientItemDto;
import com.faifly.demo.dto.patient.PatientVisitDto;
import com.faifly.demo.dto.patient.PatientsPageResponseDto;
import com.faifly.demo.dto.patient.VisitDoctorDto;
import com.faifly.demo.models.Doctor;
import com.faifly.demo.models.Patient;
import com.faifly.demo.models.Visit;
import com.faifly.demo.repository.DoctorPatientCountProjection;
import com.faifly.demo.repository.PatientRepository;
import com.faifly.demo.repository.VisitRepository;
import com.faifly.demo.repository.specification.PatientSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final VisitRepository visitRepository;

    @Transactional(readOnly = true)
    public PatientsPageResponseDto getPatients(int page, int size, String search, List<Long> doctorIds) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Patient> patientPage = patientRepository.findAll(
                PatientSpecifications.withFilters(search, doctorIds),
                pageable
        );

        if (patientPage.isEmpty()) {
            return PatientsPageResponseDto.builder()
                    .data(Collections.emptyList())
                    .count(0L)
                    .build();
        }

        List<Patient> patients = patientPage.getContent();
        List<Long> patientIds = patients.stream().map(Patient::getId).toList();

        List<Visit> latestVisits = visitRepository.findLatestVisitsByPatientIds(patientIds);

        Map<Long, List<Visit>> latestVisitsByPatient = latestVisits.stream()
                .collect(Collectors.groupingBy(v -> v.getPatient().getId()));

        Set<Long> involvedDoctorIds = latestVisits.stream()
                .map(v -> v.getDoctor().getId())
                .collect(Collectors.toSet());

        Map<Long, Long> doctorPatientCounts = new HashMap<>();
        if (!involvedDoctorIds.isEmpty()) {
            List<DoctorPatientCountProjection> counts = visitRepository.countUniquePatientsForDoctors(involvedDoctorIds);
            for (DoctorPatientCountProjection projection : counts) {
                doctorPatientCounts.put(projection.getDoctorId(), projection.getTotalPatients());
            }
        }

        List<PatientItemDto> data = patients.stream().map(patient -> {
            List<Visit> patientVisits = latestVisitsByPatient.getOrDefault(patient.getId(), Collections.emptyList());

            List<PatientVisitDto> visitDtos = patientVisits.stream().map(visit -> {
                Doctor doc = visit.getDoctor();
                long totalPatientsForDoc = doctorPatientCounts.getOrDefault(doc.getId(), 0L);

                return PatientVisitDto.builder()
                        .start(visit.getStartDateTime())
                        .end(visit.getEndDateTime())
                        .doctor(VisitDoctorDto.builder()
                                .firstName(doc.getFirstName())
                                .lastName(doc.getLastName())
                                .totalPatients(totalPatientsForDoc)
                                .build())
                        .build();
            }).toList();

            return PatientItemDto.builder()
                    .firstName(patient.getFirstName())
                    .lastName(patient.getLastName())
                    .lastVisits(visitDtos)
                    .build();
        }).toList();

        return PatientsPageResponseDto.builder()
                .data(data)
                .count(patientPage.getTotalElements())
                .build();
    }
}