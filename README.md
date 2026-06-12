# URL Shortener

A RESTful URL Shortener application built with Spring Boot and MySQL that converts long URLs into compact, shareable links. The application supports custom aliases, URL redirection, visit tracking, and basic URL statistics through dedicated APIs.

## Overview

URL shortening services are commonly used to transform lengthy URLs into concise and easy-to-share links while maintaining access to the original destination.

This project implements a URL Shortener backend that allows users to create short URLs, define custom aliases, redirect users to original URLs, track visits, and retrieve usage statistics. The project focuses on backend engineering concepts such as REST API design, layered architecture, request validation, exception handling, entity relationships, and database interaction using Spring Boot and Spring Data JPA.

## Purpose

The primary goal of this project was to explore backend development beyond traditional CRUD operations by implementing:

* URL shortening and redirection
* Custom alias management
* Visit tracking
* Statistics generation
* Layered architecture
* API documentation

## Features

* Generate unique short URLs
* Create custom aliases for shortened URLs
* Redirect users to original URLs
* Track URL visits on every redirection
* Retrieve URL statistics including total visits
* Request validation using Bean Validation
* Centralized exception handling
* Swagger/OpenAPI documentation
* Layered architecture following Spring Boot best practices

## Tech Stack

* Java 17
* Spring Boot 3
* Spring Data JPA
* Hibernate
* MySQL
* Lombok
* Bean Validation
* Swagger/OpenAPI
* Maven

## Architecture

```text
Client
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
MySQL

Validation Layer
Global Exception Handler
```

## Application Flow

```text
Create URL
    ↓
Generate Short Code / Custom Alias
    ↓
Store URL
    ↓
User Accesses Short URL
    ↓
Track Visit
    ↓
Redirect To Original URL
    ↓
Retrieve Statistics
```

## Project Structure

```text
src/main/java/com/shubham/urlshortener

├── controller
├── service
├── repository
├── entity
├── dto
│   ├── request
│   └── response
├── exception
├── util
└── config
```

## Database Schema

### urls

| Column       | Description              |
| ------------ | ------------------------ |
| id           | Unique identifier        |
| original_url | Original destination URL |
| short_code   | Generated short code     |
| custom_alias | User-defined alias       |
| created_at   | URL creation timestamp   |

### url_visits

| Column     | Description       |
| ---------- | ----------------- |
| id         | Unique identifier |
| url_id     | Associated URL    |
| visited_at | Visit timestamp   |

## API Endpoints

| Method | Endpoint                      | Description              |
| ------ | ----------------------------- | ------------------------ |
| POST   | `/api/urls`                   | Create a short URL       |
| GET    | `/s/{shortCode}`              | Redirect to original URL |
| GET    | `/api/urls/{shortCode}/stats` | Retrieve URL statistics  |

## Sample API Usage

### Create Short URL

**Request**

```http
POST /api/urls
```

```json
{
  "originalUrl": "https://spring.io",
  "customAlias": "spring"
}
```

**Response**

```json
{
  "success": true,
  "message": "Short URL created successfully",
  "data": {
    "id": "f3e6c4c2-xxxx-xxxx-xxxx-xxxxxxxxxxxx",
    "originalUrl": "https://spring.io",
    "shortCode": "spring",
    "shortUrl": "http://localhost:8080/s/spring"
  }
}
```

### Redirect To Original URL

**Request**

```http
GET /s/spring
```

The application redirects the user to:

```text
https://spring.io
```

### Get URL Statistics

**Request**

```http
GET /api/urls/spring/stats
```

**Response**

```json
{
  "success": true,
  "message": "URL statistics fetched successfully",
  "data": {
    "originalUrl": "https://spring.io",
    "shortCode": "spring",
    "totalClicks": 10,
    "createdAt": "2026-06-02T10:30:00"
  }
}
```

## Key Backend Concepts Demonstrated

* RESTful API Design
* Layered Architecture (Controller → Service → Repository)
* DTO-Based Request and Response Design
* Bean Validation
* Global Exception Handling using `@RestControllerAdvice`
* Spring Data JPA and Hibernate
* Entity Relationships (`Url` ↔ `UrlVisit`)
* Custom Alias Validation and Collision Handling
* URL Visit Tracking
* API Documentation with Swagger/OpenAPI

## Running Locally

### Clone Repository

```bash
git clone https://github.com/<your-username>/url-shortener.git
cd url-shortener
```

### Create Database

```sql
CREATE DATABASE url_shortener;
```

### Configure Database

Update the database credentials in:

```text
src/main/resources/application.yml
```

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/url_shortener
    username: root
    password: root
```

### Run Application

```bash
mvn spring-boot:run
```

Application will start on:

```text
http://localhost:8080
```

## API Documentation

Swagger UI is available at:

```text
http://localhost:8080/swagger-ui/index.html
```

## Future Enhancements

* Docker Containerization
* Redis Caching
* URL Expiration Support
* Rate Limiting
* Authentication and Authorization
* QR Code Generation

## What This Project Demonstrates

This project showcases practical backend development skills including API design, data persistence, validation, exception handling, entity relationships, URL redirection, visit tracking, and API documentation using Spring Boot and MySQL.

---
<!-- Updated on Jun 2026 --> 

## Author

**Shubham Kumar**

Feel free to explore the project, raise issues, or suggest improvements. Contributions and feedback are always welcome.
