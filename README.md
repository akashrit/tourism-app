# Smart Tourism Client Service Assignment Documentation

## 1. Objective

The objective of this assignment is to create a Spring Boot client application that integrates with an externally provided Smart Tourism service.

The application should:

* Consume REST APIs
* Consume streaming XML temperature data
* Register callback endpoints
* Receive external pushed data
* Store selected tourist places
* Expose APIs for client consumption
* Implement secure endpoint communication

---

# 2. System Architecture

Smart Tourism Application (Vert.x Based)

↓

REST APIs + XML SSE Streams

↓

Spring Boot Client Service

↓

WebClient + Reactive Processing

↓

Persistence Layer (H2)

↓

Secure Callback Endpoint

↓

UI / Swagger / REST APIs

---

# 3. Technologies Used

Java 21

Spring Boot 3.x

Spring WebFlux

Spring Data JPA

H2 Database

Jackson XML

Spring MVC

Thymeleaf

Lombok

Maven

Reactive Flux / Mono

---

# 4. Requirements Implementation

## Requirement 1

Fetch available tourist places.

External API:

GET /v1/tourist-places

Implementation:

WebClient fetches data from external service.

Exposed API:

GET /api/cities

Response:

[
{id:2,place:"Paris"}
]

---

## Requirement 2

Select tourist place.

External API:

POST /v1/select-tour/{id}

Implemented:

POST /api/cities/{id}

Behavior:

* validates input
* stores selection
* calls external API

---

## Requirement 3

Get selected tourist places.

External API:

GET /v1/my-tourist-places

Implemented:

GET /api/cities/selected

---

## Requirement 4

Consume streaming temperatures.

External API:

GET /v1/temperatures

Characteristics:

* SSE
* XML payload
* Infinite stream

Implementation:

WebClient

↓

Flux<String>

↓

XML Mapper

↓

DTO Conversion

↓

Logging

---

## Requirement 5

Create secure callback endpoint.

Implemented:

POST /v1/receive-all-temperatures

Security:

hostname

↓

Base64 encode

↓

Authorization header validation

---

## Requirement 6

Register callback endpoint.

Implemented:

Application startup automatically performs:

POST /v1/api-endpoint

Registers:

http://localhost:8080/v1/receive-all-temperatures

---

# 5. Reactive Flow

Temperature SSE Stream

↓

WebClient

↓

Flux<String>

↓

XML Parse

↓

DTO

↓

Business Logic

↓

Logging

---

# 6. Database

H2 In-Memory

Stores:

Selected tourist ids

---

# 7. Final Outcome

The application:

✓ Integrates with external system

✓ Handles streaming

✓ Handles callbacks

✓ Provides REST APIs

✓ Provides UI dashboard

✓ Implements reactive programming

✓ Demonstrates system integration
