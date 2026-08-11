package com.faifly.demo.mapper;

import com.faifly.demo.config.MapperConfig;
import com.faifly.demo.dto.CreateVisitRequestDto;
import com.faifly.demo.dto.VisitResponseDto;
import com.faifly.demo.models.Visit;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", config = MapperConfig.class)
public interface VisitMapper {

    @Mapping(source = "start", target = "startDateTime")
    @Mapping(source = "end", target = "endDateTime")
    @Mapping(source = "patientId", target = "patient.id")
    @Mapping(source = "doctorId", target = "doctor.id")
    Visit toModel(CreateVisitRequestDto visitRequestDto);

    @Mapping(source = "startDateTime", target = "start")
    @Mapping(source = "endDateTime", target = "end")
    @Mapping(target = "patientFullName",
            expression = "java(visit.getPatient().getFullName())")
    @Mapping(target = "doctorFullName",
            expression = "java(visit.getDoctor().getFullName())")
    VisitResponseDto toDto(Visit visit);

}
