package com.kunalgupte.buddyrentals.service;

import com.kunalgupte.buddyrentals.dto.BookingDto;

import java.util.List;
import java.util.Optional;

public interface BookingService {

    List<BookingDto> getAllBookings(Optional<String> status, Optional<Long> buddyId, Optional<Long> customerId);

    BookingDto getBookingById(Long id);

    BookingDto createBooking(BookingDto booking);

    BookingDto updateBooking(Long id, BookingDto booking);

    void cancelBooking(Long id);

    BookingDto completeBooking(Long bookingId);

    List<BookingDto> getBookingsByBuddy(Long buddyId, Optional<String> status);

    List<BookingDto> getBookingsByCustomer(Long customerId, Optional<String> status);
}

