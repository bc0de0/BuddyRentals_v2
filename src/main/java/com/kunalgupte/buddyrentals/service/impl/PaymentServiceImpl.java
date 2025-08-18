package com.kunalgupte.buddyrentals.service.impl;

import com.kunalgupte.buddyrentals.dto.PaymentDto;
import com.kunalgupte.buddyrentals.service.PaymentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentServiceImpl implements PaymentService {
    @Override
    public List<PaymentDto> getAllPayments(Optional<String> status, Optional<Long> bookingId) {
        return List.of();
    }

    @Override
    public PaymentDto getPaymentById(Long id) {
        return null;
    }

    @Override
    public PaymentDto createPayment(PaymentDto payment, Long customerId) {
        return null;
    }

    @Override
    public PaymentDto updatePayment(Long id, PaymentDto payment) {
        return null;
    }

    @Override
    public void deletePayment(Long id) {

    }

    @Override
    public List<PaymentDto> getPaymentsByCustomer(Long customerId, Optional<String> status) {
        return List.of();
    }
}
