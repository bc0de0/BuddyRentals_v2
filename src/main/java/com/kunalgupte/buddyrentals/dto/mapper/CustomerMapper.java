package com.kunalgupte.buddyrentals.dto.mapper;

import com.kunalgupte.buddyrentals.dto.CustomerDto;
import com.kunalgupte.buddyrentals.entities.Customer;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class CustomerMapper {

    // Entity -> DTO
    public CustomerDto toDto(Customer customer) {
        if (customer == null) return null;

        return new CustomerDto(
                customer.getId(),
                customer.getUser(),
                customer.getPaymentPreference(),
                customer.getLoyaltyPoints()
        );
    }

    // DTO -> Entity
    public Customer toEntity(CustomerDto dto) {
        if (dto == null) return null;

        Customer customer = new Customer();
        customer.setId(dto.id());
        customer.setUser(dto.user());
        customer.setPaymentPreference(dto.paymentPreference());
        customer.setLoyaltyPoints(dto.loyaltypoints());
        return customer;
    }

    // List mapping
    public List<CustomerDto> toDtoList(List<Customer> customers) {
        if (customers == null) return Collections.emptyList();
        return customers.stream().map(this::toDto).toList();
    }

    public List<Customer> toEntityList(List<CustomerDto> dtos) {
        if (dtos == null) return Collections.emptyList();
        return dtos.stream().map(this::toEntity).toList();
    }
}

