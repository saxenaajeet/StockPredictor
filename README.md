# Stock Predictor Spring Boot Backend

This project is the Spring Boot backend for an AI-powered stock assistant application.

The backend currently contains three main modules:

1. User Module
2. Stock Module
3. Trade Module

The goal is to allow users to register, manage their stock trades, fetch stock-related information, and later connect this data with a Python-based AI/LLM service for stock analysis and recommendations.

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Validation
- Spring Security
- PostgreSQL
- Lombok
- Gradle

---

## Project Structure

```text
com.ooline.stockpredictor
 ├── common
 │    ├── config
 │    ├── exception
 │    └── responses
 │
 ├── user
 │    ├── controller
 │    ├── dto
 │    ├── model
 │    ├── repository
 │    └── service
 │
 ├── stock
 │    ├── controller
 │    ├── dto
 │    ├── model
 │    └── services
 │
 └── trade
      ├── controller
      ├── dto
      ├── model
      ├── repository
      └── service
