package com.kunalgupte.buddyrentals.dto.mapper;

import com.kunalgupte.buddyrentals.dto.RideRequestDto;
import com.kunalgupte.buddyrentals.entities.Buddy;
import com.kunalgupte.buddyrentals.entities.Customer;
import com.kunalgupte.buddyrentals.entities.RideRequest;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

@Component
public class RideRequestMapper {

    // Entity -> DTO
    public RideRequestDto toDto(RideRequest rideRequest) {
        if (rideRequest == null) return null;

        return new RideRequestDto(
                rideRequest.getId(),
                rideRequest.getCustomer() != null ? rideRequest.getCustomer().getId() : null,
                rideRequest.getPickupAddress(),
                rideRequest.getDropAddress(),
                rideRequest.getPickupLatitude(),
                rideRequest.getPickupLongitude(),
                rideRequest.getDropLatitude(),
                rideRequest.getDropLongitude(),
                rideRequest.getEstimatedFare(),
                rideRequest.getStatus(),
                rideRequest.getAcceptedBuddy() != null ? rideRequest.getAcceptedBuddy().getId() : null,
                rideRequest.getRequestedAt(),
                rideRequest.getAcceptedAt(),
                rideRequest.getCancelledAt(),
                rideRequest.getExpiredAt()
        );
    }

    // DTO -> Entity
    public RideRequest toEntity(RideRequestDto dto, Customer customer, Buddy acceptedBuddy) {
        if (dto == null) return null;

        RideRequest rideRequest = new RideRequest();
        rideRequest.setId(dto.id());
        rideRequest.setCustomer(customer);               // actual entity
        rideRequest.setPickupAddress(dto.pickupAddress());
        rideRequest.setDropAddress(dto.dropAddress());
        rideRequest.setPickupLatitude(dto.pickupLatitude());
        rideRequest.setPickupLongitude(dto.pickupLongitude());
        rideRequest.setDropLatitude(dto.dropLatitude());
        rideRequest.setDropLongitude(dto.dropLongitude());
        rideRequest.setEstimatedFare(dto.estimatedFare());
        rideRequest.setStatus(dto.status());
        rideRequest.setAcceptedBuddy(acceptedBuddy);    // actual entity
        rideRequest.setRequestedAt(dto.requestedAt());
        rideRequest.setAcceptedAt(dto.acceptedAt());
        rideRequest.setCancelledAt(dto.cancelledAt());
        rideRequest.setExpiredAt(dto.expiredAt());
        return rideRequest;
    }

    // List mapping
    public List<RideRequestDto> toDtoList(List<RideRequest> requests) {
        if (requests == null) return Collections.emptyList();
        return requests.stream().map(this::toDto).toList();
    }

    public List<RideRequest> toEntityList(List<RideRequestDto> dtos, List<Customer> customers, List<Buddy> buddies) {
        if (dtos == null || customers == null || buddies == null) return Collections.emptyList();

        return IntStream.range(0, dtos.size())
                .mapToObj(i -> toEntity(dtos.get(i), customers.get(i), buddies.get(i)))
                .toList();
    }
}

