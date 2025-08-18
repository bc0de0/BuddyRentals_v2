package com.kunalgupte.buddyrentals.dto.mapper;

import com.kunalgupte.buddyrentals.dto.PaymentDto;
import com.kunalgupte.buddyrentals.entities.Booking;
import com.kunalgupte.buddyrentals.entities.Payment;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

@Component
public class PaymentMapper {

    // Entity -> DTO
    public PaymentDto toDto(Payment payment) {
        if (payment == null) return null;

        return new PaymentDto(
                payment.getId(),
                payment.getBooking() != null ? payment.getBooking().getId() : null,
                payment.getAmount(),
                payment.getMethod(),
                payment.getStatus(),
                payment.getPaidAt(),
                payment.getCreatedAt()
        );
    }

    // DTO -> Entity
    public Payment toEntity(PaymentDto dto, Booking booking) {
        if (dto == null) return null;

        Payment payment = new Payment();
        payment.setId(dto.id());
        payment.setBooking(booking);  // set actual Booking entity
        payment.setAmount(dto.amount());
        payment.setMethod(dto.method());
        payment.setStatus(dto.status());
        payment.setPaidAt(dto.paidAt());
        payment.setCreatedAt(dto.createdAt());
        return payment;
    }

    // List mapping
    public List<PaymentDto> toDtoList(List<Payment> payments) {
        if (payments == null) return Collections.emptyList();
        return payments.stream().map(this::toDto).toList();
    }

    public List<Payment> toEntityList(List<PaymentDto> dtos, List<Booking> bookings) {
        if (dtos == null || bookings == null) return Collections.emptyList();

        return IntStream.range(0, dtos.size())
                .mapToObj(i -> toEntity(dtos.get(i), bookings.get(i)))
                .toList();
    }
}

