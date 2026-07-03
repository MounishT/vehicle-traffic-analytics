package com.vta.service.interfaces;

import com.vta.dto.response.PagedResponse;
import com.vta.entity.SpeedRecord;

import java.util.List;

public interface SpeedDetectionService {
    PagedResponse<SpeedRecord> getSpeedRecords(Long vehicleId, int page, int size);
    List<SpeedRecord> getOverspeedVehicles();
    long getOverspeedCount();
}
