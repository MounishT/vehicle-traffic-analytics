package com.vta.service.interfaces;

import com.vta.dto.request.TripRequest;
import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.TripResponse;

public interface TripService {
    PagedResponse<TripResponse> getAllTrips(int page, int size, String sortBy, String sortDir, String search);
    TripResponse getTripById(Long id);
    TripResponse createTrip(TripRequest request);
    TripResponse updateTrip(Long id, TripRequest request);
    void deleteTrip(Long id);
}
