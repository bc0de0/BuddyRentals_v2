package com.kunalgupte.buddyrentals.entities;

import com.kunalgupte.buddyrentals.entities.valueobjects.License;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "buddies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Buddy {

    @Id
    private Long id; // Same as User ID (1:1)

    @OneToOne
    @MapsId // Shares primary key with User
    @JoinColumn(name = "user_id")
    private User user;

    @Embedded
    private License license;

    @OneToOne(mappedBy = "buddy", cascade = CascadeType.ALL, orphanRemoval = true)
    private Vehicle vehicle;

    @Column(nullable = false)
    private boolean active; // Is this buddy currently available?
}

