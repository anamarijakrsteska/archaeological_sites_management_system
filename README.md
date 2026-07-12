# Archaeological Sites Management System
A full-stack web application for managing archaeological sites, developed with Spring Boot and Maven. The application follows the MVC pattern with a layered architecture (Controller–Service–Repository) and provides secure CRUD operations, dynamic filtering, pagination, and role-based access control.

## Features
* CRUD operations (Create, Read, Update, and Delete) for archaeological sites
* Dynamic filtering by:
  * Site name
  * Area size
  * Rating
  * Historical period
  * Location
* Pagination support
* Close archaeological sites
* User authentication and authorization using Spring Security
* Role-based access control (Admin/User)
* Server-side rendered web interface using Thymeleaf

## Technologies
* Backend: Java, Spring Boot, Spring Data JPA, Spring Security
* Frontend: HTML, Thymeleaf
* Build Tool: Maven
* Querying: JPA Specifications
* Security: Authentication and Authorization


## Project Architecture
* Entity Model – Represents the application domain entities and their relationships.
* Repository Layer – Handles database access using Spring Data JPA.
* Service Layer – Contains business logic and application rules.
* Controller Layer – Manages HTTP requests and responses.
* Spring Security Configuration – Provides authentication, authorization, and access control.

## How to Run
1. Clone the repository.
2. Open the project using **IntelliJ IDEA** or another Java IDE with Maven support.
3. Select **File → Open** and choose the project's **`pom.xml`** file.
4. Run the Spring Boot application.
5. Open your browser and navigate to: http://localhost:8080

## Learning Outcomes
This project demonstrates practical experience with:
* Spring Boot application development
* Layered software architecture
* CRUD operations
* Spring Security
* Dynamic querying using JPA Specifications
* Pagination
* Thymeleaf server-side rendering
* MVC design pattern
