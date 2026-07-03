package com.vta.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PassengerResponse {
    private Long id;
    private Long detectionId;
    private String type;
    private Double confidence;
    private Integer count;
    private Double seatOccupancyPercentage;
}
