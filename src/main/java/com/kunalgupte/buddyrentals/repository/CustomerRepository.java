package com.kunalgupte.buddyrentals.repository;

import com.kunalgupte.buddyrentals.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}

