# Spring Boot JWT Authentication

A Spring Boot application implementing JWT-based Authentication and Authorization using Spring Security.

## Features

* User Registration
* Password Encryption using BCrypt
* JWT Token Generation & Validation
* Stateless Authentication
* Role-Based Authorization (`ROLE_USER`, `ROLE_ADMIN`)
* Custom JWT Filter

## Tech Stack

* Java
* Spring Boot
* Spring Security
* JWT (JJWT)
* Spring Data JPA
* MySQL
* Maven

## API Endpoints

### Register User

```http
POST /user/save
```

### Generate JWT

```http
POST /authtoken/Generation
```

### User Access

```http
GET /user
```

Required Role:

```text
ROLE_USER
```

### Admin Access

```http
GET /admin
```

Required Role:

```text
ROLE_ADMIN
```

## Authentication Flow

```text
User Login
    ↓
Credentials Validated
    ↓
JWT Generated
    ↓
Client Sends JWT
    ↓
JwtFilter Validates Token
    ↓
Access Granted
```

## Authorization Header

```http
Authorization: Bearer <JWT_TOKEN>
```

## Key Concepts

* Spring Security
* AuthenticationManager
* UserDetailsService
* JWT Claims
* SecurityContextHolder
* OncePerRequestFilter
* Stateless Authentication
* Role-Based Access Control

Author

Rajesh Dakuri

## Run

```bash
mvn spring-boot:run
```
