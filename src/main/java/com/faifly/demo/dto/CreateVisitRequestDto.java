package com.faifly.demo.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CreateVisitRequestDto {
    @NotNull
    @FutureOrPresent(message = "Visit start time cannot be in the past")
    private LocalDateTime start;

    @NotNull
    private LocalDateTime end;

    @NotNull
    @Positive(message = "Patient ID must be greater than zero")
    private Long patientId;

    @NotNull
    @Positive(message = "Doctor ID must be greater than zero")
    private Long doctorId;
}
