package com.faifly.demo.service;

import com.faifly.demo.dto.CreateVisitRequestDto;
import com.faifly.demo.dto.VisitResponseDto;

public interface VisitService {
    VisitResponseDto scheduleVisit(CreateVisitRequestDto visitRequestDto);
}
