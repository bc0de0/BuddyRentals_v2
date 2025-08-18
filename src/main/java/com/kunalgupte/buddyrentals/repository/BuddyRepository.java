package com.kunalgupte.buddyrentals.repository;


import com.kunalgupte.buddyrentals.entities.Buddy;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BuddyRepository extends JpaRepository<Buddy, Long> {

    List<Buddy> findByActiveTrue();

    List<Buddy> findByUserId(Long userId);
}

