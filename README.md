# Placement Tracker API

A RESTful backend API built with Java, Spring Boot, Spring Data JPA, and MySQL to track campus and off-campus job applications.

## Tech Stack
- Java 25
- Spring Boot 4.2.0 (Spring Web, Spring Data JPA, Validation)
- MySQL 8
- Apache Maven

## Architecture
- `ApplicationEntry` — JPA entity mapped to the `applications` table with Jakarta Bean Validation
- `ApplicationRepository` — Spring Data JPA repository with case-insensitive status filtering
- `ApplicationService` — Business logic layer (input trimming and status normalization)
- `ApplicationController` — REST endpoints under `/api/applications`
- `GlobalExceptionHandler` — Returns field-level `400 Bad Request` messages on invalid input

## API Endpoints
- `GET /api/applications` — List all applications (optional `?status=APPLIED` filter)
- `POST /api/applications` — Create a new application entry
- `PUT /api/applications/{id}` — Update an existing application entry
- `DELETE /api/applications/{id}` — Delete an application entry

## Run Locally
1. Create the MySQL database:
   `CREATE DATABASE placement_tracker_db;`
2. Set your MySQL password as an environment variable (PowerShell):
   `$env:DB_PASSWORD="your_mysql_password"`
3. Start the server:
   `.\mvnw.cmd spring-boot:run`
