package com.vta.service.impl;

import com.vta.dto.request.TripRequest;
import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.TripResponse;
import com.vta.entity.Trip;
import com.vta.exception.ResourceNotFoundException;
import com.vta.mapper.TripMapper;
import com.vta.repository.TripRepository;
import com.vta.service.interfaces.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TripServiceImpl implements TripService {

    private final TripRepository tripRepository;
    private final TripMapper tripMapper;

    @Override
    public PagedResponse<TripResponse> getAllTrips(int page, int size, String sortBy, String sortDir, String search) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Trip> trips = tripRepository.findAll(pageable);
        List<TripResponse> content = trips.getContent().stream().map(tripMapper::toResponse).collect(Collectors.toList());
        return PagedResponse.<TripResponse>builder()
            .content(content).page(trips.getNumber()).size(trips.getSize())
            .totalElements(trips.getTotalElements()).totalPages(trips.getTotalPages())
            .first(trips.isFirst()).last(trips.isLast()).empty(trips.isEmpty()).build();
    }

    @Override
    public TripResponse getTripById(Long id) {
        Trip trip = tripRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Trip", "id", id));
        return tripMapper.toResponse(trip);
    }

    @Override
    @Transactional
    public TripResponse createTrip(TripRequest request) {
        Trip trip = Trip.builder()
            .driverName(request.getDriverName())
            .source(request.getSource())
            .destination(request.getDestination())
            .distanceKm(request.getDistanceKm())
            .startTime(request.getStartTime())
            .expectedArrivalTime(request.getExpectedArrivalTime())
            .passengerCount(request.getPassengerCount())
            .build();
        trip = tripRepository.save(trip);
        return tripMapper.toResponse(trip);
    }

    @Override
    @Transactional
    public TripResponse updateTrip(Long id, TripRequest request) {
        Trip trip = tripRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Trip", "id", id));
        trip.setDriverName(request.getDriverName());
        trip.setSource(request.getSource());
        trip.setDestination(request.getDestination());
        trip.setDistanceKm(request.getDistanceKm());
        trip.setPassengerCount(request.getPassengerCount());
        trip = tripRepository.save(trip);
        return tripMapper.toResponse(trip);
    }

    @Override
    @Transactional
    public void deleteTrip(Long id) {
        Trip trip = tripRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Trip", "id", id));
        trip.setIsDeleted(true);
        tripRepository.save(trip);
    }
}
