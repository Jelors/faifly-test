package com.faifly.demo.controller;

import com.faifly.demo.dto.CreateVisitRequestDto;
import com.faifly.demo.dto.VisitResponseDto;
import com.faifly.demo.service.VisitService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/visits")
@Tag(name = "Visits manager")
public class VisitController {
    private final VisitService visitService;

    public VisitController(VisitService visitService) {
        this.visitService = visitService;
    }

    @PostMapping
    @Operation(summary = "Schedule a new visit")
    public ResponseEntity<VisitResponseDto> scheduleVisit(
            @RequestBody @Valid CreateVisitRequestDto visitRequestDto
    ) {
        return new ResponseEntity<>(
                visitService.createVisit(visitRequestDto),
                HttpStatus.CREATED
        );
    }

}
