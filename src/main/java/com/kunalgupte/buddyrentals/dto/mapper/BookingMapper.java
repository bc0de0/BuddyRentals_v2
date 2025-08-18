package com.kunalgupte.buddyrentals.dto.mapper;

import com.kunalgupte.buddyrentals.dto.BookingDto;
import com.kunalgupte.buddyrentals.entities.Booking;
import com.kunalgupte.buddyrentals.entities.Buddy;
import com.kunalgupte.buddyrentals.entities.Customer;
import com.kunalgupte.buddyrentals.entities.RideRequest;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

@Component
public class BookingMapper {

    // Entity -> DTO
    public BookingDto toDto(Booking booking) {
        if (booking == null) return null;

        return new BookingDto(
                booking.getId(),
                booking.getRideRequest() != null ? booking.getRideRequest().getId() : null,
                booking.getCustomer() != null ? booking.getCustomer().getId() : null,
                booking.getBuddy() != null ? booking.getBuddy().getId() : null,
                booking.getStartTime(),
                booking.getEndTime(),
                booking.getFare(),
                booking.getDistanceKm(),
                booking.getDurationMinutes(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getCompletedAt(),
                booking.getCancelledAt()
        );
    }

    // DTO -> Entity
    public Booking toEntity(BookingDto dto, Customer customer, Buddy buddy, RideRequest rideRequest) {
        if (dto == null) return null;

        Booking booking = new Booking();
        booking.setId(dto.id());
        booking.setCustomer(customer);       // pass actual entity
        booking.setBuddy(buddy);             // pass actual entity
        booking.setRideRequest(rideRequest); // pass actual entity
        booking.setStartTime(dto.startTime());
        booking.setEndTime(dto.endTime());
        booking.setFare(dto.fare());
        booking.setDistanceKm(dto.distanceKm());
        booking.setDurationMinutes(dto.durationMinutes());
        booking.setStatus(dto.status());
        booking.setCreatedAt(dto.createdAt());
        booking.setCompletedAt(dto.completedAt());
        booking.setCancelledAt(dto.cancelledAt());
        return booking;
    }

    // List mapping
    public List<BookingDto> toDtoList(List<Booking> bookings) {
        if (bookings == null) return Collections.emptyList();
        return bookings.stream().map(this::toDto).toList();
    }

    public List<Booking> toEntityList(List<BookingDto> dtos, List<Customer> customers, List<Buddy> buddies, List<RideRequest> requests) {
        if (dtos == null) return Collections.emptyList();

        return IntStream.range(0, dtos.size())
                .mapToObj(i -> toEntity(dtos.get(i), customers.get(i), buddies.get(i), requests.get(i)))
                .toList();
    }
}

