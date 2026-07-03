package com.vta.service.interfaces;

import com.vta.dto.response.PassengerResponse;

import java.util.List;

public interface PassengerService {
    List<PassengerResponse> getPassengersByDetectionId(Long detectionId);
}
