package com.kunalgupte.buddyrentals.repository;


import com.kunalgupte.buddyrentals.entities.Booking;
import com.kunalgupte.buddyrentals.entities.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByCustomerId(Long customerId);

    List<Booking> findByBuddyId(Long buddyId);

    List<Booking> findByStatus(BookingStatus status);
}

