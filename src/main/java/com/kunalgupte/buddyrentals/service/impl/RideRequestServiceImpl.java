package com.kunalgupte.buddyrentals.service.impl;

import com.kunalgupte.buddyrentals.dto.BookingDto;
import com.kunalgupte.buddyrentals.dto.RideRequestDto;
import com.kunalgupte.buddyrentals.service.RideRequestService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RideRequestServiceImpl implements RideRequestService {
    @Override
    public List<RideRequestDto> getAllRideRequests(Optional<String> status, Optional<Long> customerId, Optional<Long> acceptedBuddyId) {
        return List.of();
    }

    @Override
    public RideRequestDto getRideRequestById(Long id) {
        return null;
    }

    @Override
    public RideRequestDto createRideRequest(RideRequestDto rideRequest) {
        return null;
    }

    @Override
    public RideRequestDto updateRideRequest(Long id, RideRequestDto rideRequest) {
        return null;
    }

    @Override
    public void cancelRideRequest(Long id) {

    }

    @Override
    public List<RideRequestDto> getAvailableRideRequests(Optional<Double> lat, Optional<Double> lng, Optional<Double> radiusKm) {
        return List.of();
    }

    @Override
    public BookingDto acceptRideRequest(Long id, Long buddyId) {
        return null;
    }

    @Override
    public List<RideRequestDto> getRideRequestsByCustomer(Long customerId, Optional<String> status) {
        return List.of();
    }
}
