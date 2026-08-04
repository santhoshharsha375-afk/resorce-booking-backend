# Resource Booking System Backend

A Spring Boot REST API for managing users, resources, bookings, and time slots. The application follows a layered architecture and uses JWT-based authentication with PostgreSQL for persistent data storage.

---

# Overview

The Resource Booking System Backend provides REST APIs that allow users to manage resources and reservations securely.

The project demonstrates backend development concepts including:

- RESTful API development
- Layered Architecture
- Spring Security
- JWT Authentication
- Spring Data JPA
- PostgreSQL Integration

---

# Features

- User Management
- Resource Management
- Booking Management
- Time Slot Management
- JWT Authentication
- Role-based architecture
- PostgreSQL database integration

---

# Technologies Used

- Java
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- PostgreSQL
- Maven

---

# Project Architecture

```
Controller
      ↓
Service
      ↓
Repository
      ↓
PostgreSQL Database
```

Each layer has a specific responsibility, making the application modular and easier to maintain.

---

# Project Structure

```
src/main/java

controller/
security/
service/
repo/
model/

application.properties
```

---

# API Modules

### Authentication

- Generate JWT Token

### Users

- Create User
- Get All Users
- Get User By ID
- Delete User

### Resources

- Create Resource
- View Resources

### Bookings

- Create Booking
- View Bookings
- Get Booking By ID
- Delete Booking

### Time Slots

- Create Time Slot
- View Time Slots

---

# Installation

Clone the repository

```bash
git clone https://github.com/santhoshharsha375-afk/resorce-booking-backend.git
```

Configure PostgreSQL in:

```
application.properties
```

Run

```
ResourceBookingSystemBackendApplication.java
```

---

# Future Improvements

- Update APIs
- Role-based authorization
- Email notifications
- Booking conflict validation
- Swagger documentation
- Docker deployment
- Unit testing

---

# Author

**Y.H.N.V. Santhosh**

B.Tech – Computer Science & Information Technology

KL University

Email:
santhoshharsha375@gmail.com
