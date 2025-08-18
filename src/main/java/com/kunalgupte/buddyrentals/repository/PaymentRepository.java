package com.kunalgupte.buddyrentals.repository;


import com.kunalgupte.buddyrentals.entities.Payment;
import com.kunalgupte.buddyrentals.entities.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByBookingId(Long bookingId);

    List<Payment> findByStatus(PaymentStatus status);
}

