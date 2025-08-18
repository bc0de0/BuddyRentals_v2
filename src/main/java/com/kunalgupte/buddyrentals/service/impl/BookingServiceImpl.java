package com.kunalgupte.buddyrentals.service.impl;

import com.kunalgupte.buddyrentals.dto.BookingDto;
import com.kunalgupte.buddyrentals.service.BookingService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingServiceImpl implements BookingService {
    @Override
    public List<BookingDto> getAllBookings(Optional<String> status, Optional<Long> buddyId, Optional<Long> customerId) {
        return List.of();
    }

    @Override
    public BookingDto getBookingById(Long id) {
        return null;
    }

    @Override
    public BookingDto createBooking(BookingDto booking) {
        return null;
    }

    @Override
    public BookingDto updateBooking(Long id, BookingDto booking) {
        return null;
    }

    @Override
    public void cancelBooking(Long id) {

    }

    @Override
    public BookingDto completeBooking(Long bookingId) {
        return null;
    }

    @Override
    public List<BookingDto> getBookingsByBuddy(Long buddyId, Optional<String> status) {
        return List.of();
    }

    @Override
    public List<BookingDto> getBookingsByCustomer(Long customerId, Optional<String> status) {
        return List.of();
    }
}
