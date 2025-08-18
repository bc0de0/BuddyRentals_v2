package com.kunalgupte.buddyrentals.repository;

import com.kunalgupte.buddyrentals.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    Optional<Vehicle> findByRegistrationNumber(String registration);
}

