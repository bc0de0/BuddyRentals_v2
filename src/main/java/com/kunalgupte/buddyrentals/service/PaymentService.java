package com.kunalgupte.buddyrentals.service;

import com.kunalgupte.buddyrentals.dto.PaymentDto;

import java.util.List;
import java.util.Optional;

public interface PaymentService {

    List<PaymentDto> getAllPayments(Optional<String> status, Optional<Long> bookingId);

    PaymentDto getPaymentById(Long id);

    PaymentDto createPayment(PaymentDto payment, Long customerId);

    PaymentDto updatePayment(Long id, PaymentDto payment);

    void deletePayment(Long id);

    List<PaymentDto> getPaymentsByCustomer(Long customerId, Optional<String> status);
}

