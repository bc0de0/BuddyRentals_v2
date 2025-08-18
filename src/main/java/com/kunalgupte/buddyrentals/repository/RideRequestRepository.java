package com.kunalgupte.buddyrentals.repository;


import com.kunalgupte.buddyrentals.entities.RideRequest;
import com.kunalgupte.buddyrentals.entities.enums.RideRequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RideRequestRepository extends JpaRepository<RideRequest, Long> {

    List<RideRequest> findByCustomerId(Long customerId);

    List<RideRequest> findByStatus(RideRequestStatus status);
}

