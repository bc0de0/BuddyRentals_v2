package com.kunalgupte.buddyrentals.service;

import com.kunalgupte.buddyrentals.dto.BookingDto;
import com.kunalgupte.buddyrentals.dto.RideRequestDto;

import java.util.List;
import java.util.Optional;

public interface RideRequestService {

    List<RideRequestDto> getAllRideRequests(
            Optional<String> status,
            Optional<Long> customerId,
            Optional<Long> acceptedBuddyId
    );

    RideRequestDto getRideRequestById(Long id);

    RideRequestDto createRideRequest(RideRequestDto rideRequest);

    RideRequestDto updateRideRequest(Long id, RideRequestDto rideRequest);

    void cancelRideRequest(Long id);

    List<RideRequestDto> getAvailableRideRequests(Optional<Double> lat, Optional<Double> lng, Optional<Double> radiusKm);

    BookingDto acceptRideRequest(Long id, Long buddyId);

    List<RideRequestDto> getRideRequestsByCustomer(Long customerId, Optional<String> status);
}

