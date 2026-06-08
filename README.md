# Spring Boot Calculator API

## Overview

Spring Boot Calculator API is a RESTful web service developed using Spring Boot. The project demonstrates core backend development concepts including layered architecture, DTO pattern, request validation, exception handling, API documentation, and unit testing.

This project was built as a learning project to understand how real-world Spring Boot applications are structured and developed.

---

## Features

* Addition, Subtraction, Multiplication, and Division operations
* GET and POST REST APIs
* Request and Response DTOs
* Bean Validation using `@Valid` and `@NotNull`
* Custom Business Exception Handling
* Global Exception Handling using `@RestControllerAdvice`
* ResponseEntity-based API responses
* Swagger/OpenAPI Documentation
* Constructor-based Dependency Injection
* Unit Testing using JUnit 5

---

## Tech Stack

* Java 17
* Spring Boot
* Maven
* Swagger/OpenAPI
* JUnit 5

---

## Project Structure

```text
src/main/java/com/example/calculator

├── controller
│   └── CalculatorController

├── service
│   └── CalculatorService

├── dto
│   ├── CalculatorRequest
│   ├── CalculatorResponse
│   └── ErrorResponse

├── exception
│   ├── GlobalExceptionHandler
│   └── InvalidCalculationException

├── config
│   └── OpenApiConfig

└── CalculatorApplication
```

---

## API Endpoints

### GET Endpoints

| Method | Endpoint  | Description          |
| ------ | --------- | -------------------- |
| GET    | /add      | Add two numbers      |
| GET    | /subtract | Subtract two numbers |
| GET    | /multiply | Multiply two numbers |
| GET    | /divide   | Divide two numbers   |

### POST Endpoints

| Method | Endpoint  |
| ------ | --------- |
| POST   | /add      |
| POST   | /subtract |
| POST   | /multiply |
| POST   | /divide   |

### Sample Request

```json
{
  "a": 10,
  "b": 20
}
```

### Sample Response

```json
{
  "result": 30
}
```

---

## Validation

The application validates incoming requests using Bean Validation.

Example:

```json
{
  "a": 10
}
```

Response:

```json
{
  "message": "B value is required",
  "status": 400
}
```

---

## Exception Handling

The application uses:

* Custom Exception (`InvalidCalculationException`)
* Global Exception Handler (`@RestControllerAdvice`)

Example:

```json
{
  "message": "Cannot divide by zero",
  "status": 400
}
```

---

## Swagger Documentation

After starting the application:

```text
http://localhost:8080/swagger-ui/index.html
```

Swagger UI provides interactive API documentation and API testing capabilities.

---

## Running the Application

Clone the repository:

```bash
git clone <repository-url>
```

Navigate to the project directory:

```bash
cd spring-boot-calculator-api
```

Run the application:

```bash
mvn spring-boot:run
```

---

## Unit Testing

Run tests using:

```bash
mvn test
```

The project contains unit tests for:

* Addition
* Subtraction
* Multiplication
* Division
* Division by Zero Exception

---

## Learning Outcomes

Through this project, the following Spring Boot concepts were implemented:

* REST APIs
* Layered Architecture
* Dependency Injection
* DTO Pattern
* Bean Validation
* Custom Exceptions
* Global Exception Handling
* ResponseEntity
* Swagger/OpenAPI
* Unit Testing with JUnit

---

