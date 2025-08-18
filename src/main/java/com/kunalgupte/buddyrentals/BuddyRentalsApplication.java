package com.kunalgupte.buddyrentals;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.kunalgupte.buddyrentals")
public class BuddyRentalsApplication {

    public static void main(String[] args) {
        SpringApplication.run(BuddyRentalsApplication.class, args);
    }
}

