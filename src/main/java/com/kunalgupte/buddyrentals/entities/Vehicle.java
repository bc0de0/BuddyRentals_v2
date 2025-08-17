package com.kunalgupte.buddyrentals.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String registrationNumber;
    private String type; // car, bike, etc.
    private String model;

    @OneToOne
    @JoinColumn(name = "buddy_id", nullable = false)
    private Buddy buddy;
}

