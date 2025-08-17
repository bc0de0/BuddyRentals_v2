# BuddyRentals_v2

**A Modern, Role-Based Ride-Sharing Platform**  
_Open-source, professional-grade Spring Boot application with JWT security, PostgreSQL persistence, and modular architecture._

---

## Overview

BuddyRentals_v2 is a full-featured ride-sharing platform demonstrating professional software engineering practices using **Java 17** and **Spring Boot 3.5.4**. The application supports:

- Customers requesting rides
- Buddies accepting and completing rides
- Admin managing users, rides, and system configurations
- Payment tracking and reporting

Built with a **modular architecture**, it is ready for future expansion such as real-time tracking, route optimization, and multi-tenant deployments.

---

## Features

- **Role-Based Access Control:** Admin, Buddy, and Customer endpoints secured with JWT authentication
- **Entity Modeling:** Robust domain model including Users, Buddies, Customers, RideRequests, Bookings, and Payments
- **DTO Mapping:** Clean separation of API layer and persistence layer using modern Java records
- **Security:** Stateless JWT authentication, password hashing with BCrypt, and token validation via filters
- **Persistence:** PostgreSQL database with JPA/Hibernate and automatic schema generation
- **Logging & Auditing:** Detailed SQL logging and lifecycle timestamps for audit purposes
- **Scalable Architecture:** Ready for integration with microservices, caching, and external APIs

---

## Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot 3.5.4
- **ORM:** Hibernate / Spring Data JPA
- **Database:** PostgreSQL
- **Security:** Spring Security 6 + JWT, BCrypt
- **Build Tool:** Maven
- **Utilities:** Lombok

---

## Setup & Installation

### Prerequisites

- Java 17 JDK
- Maven 4.x
- PostgreSQL database
- IDE (IntelliJ, VS Code, Eclipse)

### Installation Steps

1. Clone the repository:

```bash
git clone https://github.com/yourusername/BuddyRentals_v2.git
cd BuddyRentals_v2
