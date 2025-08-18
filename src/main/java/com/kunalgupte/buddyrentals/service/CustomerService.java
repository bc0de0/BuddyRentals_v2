package com.kunalgupte.buddyrentals.service;

import com.kunalgupte.buddyrentals.dto.CustomerDto;

import java.util.List;

public interface CustomerService {

    List<CustomerDto> getAllCustomers();

    CustomerDto getCustomerById(Long id);

    CustomerDto createCustomer(CustomerDto customer);

    CustomerDto updateCustomer(Long id, CustomerDto customer);

    void deleteCustomer(Long id);
}

