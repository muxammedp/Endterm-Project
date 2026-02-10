# Cinema Management REST API (Endterm Project)

## A. Project Overview

This project is a **Spring Boot RESTful API** for managing a cinema system. It was developed as an **Endterm Project** and fully satisfies the requirements for:

* JDBC
* SOLID principles
* Design Patterns
* Component Principles
* RESTful API architecture

The system allows managing movies, showtimes, seats, bookings, and tickets using a clean layered architecture.

---

## B. REST API Documentation

### Base URL

```
http://localhost:8080
```

### Endpoints

#### Movies

* `GET /movies` – get all movies
* `POST /movies` – add new movie

Example JSON:

```json
{
  "title": "Inception",
  "durationMinutes": 148,
  "genre": "Sci-Fi",
  "director": "Christopher Nolan"
}
```

---

#### Showtimes

* `GET /showtimes`
* `POST /showtimes`

```json
{
  "movieId": 1,
  "startTime": "2026-02-10T18:00:00",
  "hallNumber": 2
}
```

---

#### Seats

* `GET /seats`
* `POST /seats`

```json
{
  "hallNumber": 1,
  "seatRow": 5,
  "seatNumber": 10
}
```

---

#### Bookings

* `GET /bookings`
* `POST /bookings`

```json
{
  "customerName": "John Doe"
}
```

---

#### Tickets

* `GET /tickets`
* `POST /tickets`

```json
{
  "bookingId": 1,
  "showtimeId": 2,
  "seatId": 15,
  "price": 2500.00
}
```

---

## C. Design Patterns

### Singleton Pattern

Used in `DatabaseManager` to ensure a single database connection source across the application.

### Factory Pattern

Used for creating domain objects (e.g., MovieFactory, TicketFactory) allowing easy extension without modifying existing code.

### Builder Pattern

Used for building complex objects like `Booking` with optional parameters.

---

## D. Component Principles

* **REP (Reuse/Release Equivalence Principle)**

    * Repository, Service, and Utils are reusable modules.

* **CCP (Common Closure Principle)**

    * Classes that change together are grouped (controllers, services, repositories).

* **CRP (Common Reuse Principle)**

    * Modules depend only on what they actually use.

---

## E. SOLID & OOP Summary

* **Single Responsibility** – Controllers, Services, Repositories have separate responsibilities.
* **Open/Closed** – Factories and interfaces allow extension.
* **Liskov Substitution** – Polymorphic usage of entities.
* **Interface Segregation** – No forced dependencies.
* **Dependency Inversion** – Services depend on abstractions.

---

## F. Database Schema

Tables:

* movies
* showtimes
* seats
* bookings
* tickets

Relations:

* showtimes → movies
* tickets → bookings, showtimes, seats

(PostgreSQL)

---

## G. System Architecture Diagram

Layered architecture:

```
Controller → Service → Repository → Database
```

---

## H. How to Run the app.Application

1. Create PostgreSQL database and tables
2. Configure `application.properties`
3. Run `app.Application.java`
4. Use Postman or curl to test endpoints

---

## I. Reflection

This project helped solidify understanding of backend architecture, RESTful APIs, JDBC integration, and professional software design principles. The use of design app.patterns and component principles made the system scalable, maintainable, and easy to extend.
