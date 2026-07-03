package com.vta.service.impl;

import com.vta.dto.response.PassengerResponse;
import com.vta.repository.PassengerRepository;
import com.vta.service.interfaces.PassengerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PassengerServiceImpl implements PassengerService {

    private final PassengerRepository passengerRepository;

    @Override
    public List<PassengerResponse> getPassengersByDetectionId(Long detectionId) {
        return passengerRepository.findByDetectionId(detectionId).stream()
            .map(p -> PassengerResponse.builder()
                .id(p.getId()).detectionId(p.getDetection().getId())
                .type(p.getType().name()).confidence(p.getConfidence())
                .count(p.getCount()).seatOccupancyPercentage(p.getSeatOccupancyPercentage())
                .build())
            .collect(Collectors.toList());
    }
}
