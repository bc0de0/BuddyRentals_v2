package com.kunalgupte.buddyrentals.service.impl;

import com.kunalgupte.buddyrentals.dto.CustomerDto;
import com.kunalgupte.buddyrentals.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Override
    public List<CustomerDto> getAllCustomers() {
        return List.of();
    }

    @Override
    public CustomerDto getCustomerById(Long id) {
        return null;
    }

    @Override
    public CustomerDto createCustomer(CustomerDto customer) {
        return null;
    }

    @Override
    public CustomerDto updateCustomer(Long id, CustomerDto customer) {
        return null;
    }

    @Override
    public void deleteCustomer(Long id) {

    }
}
