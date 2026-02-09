# LibraryLite API

## Project Overview
LibraryLite API is a Spring Boot RESTful application for managing books and reviews.
The project demonstrates REST API development, clean layered architecture,
JDBC database access, exception handling, validation, and usage of design patterns.

## Technology Stack
- Java 17
- Spring Boot
- Spring Web
- Spring JDBC
- PostgreSQL
- Gradle
- Postman

## Project Structure
The project follows a layered architecture:

- controller – REST controllers (BookController, ReviewController, HealthController)
- service – business logic (BookService, ReviewService)
- repository – database access using JdbcTemplate
- model – domain models (Book, Review, EBook, PrintedBook)
- dto – request and response objects
- exception – global exception handling
- patterns – implementation of design patterns

## Design Patterns Used
- Factory Pattern  
  Implemented in `BookFactory` to create different types of books (EBook, PrintedBook).

- Builder Pattern  
  Implemented in `ReviewBuilder` to construct Review objects step by step.

- Singleton Pattern  
  Implemented in `AppLogger`.

## REST API Endpoints

### Health Check
- GET `/health`  
  Returns application health status.

### Books API
- GET `/api/books` – get all books
- GET `/api/books/{id}` – get book by id
- POST `/api/books` – create a new book
- PUT `/api/books/{id}` – update book
- DELETE `/api/books/{id}` – delete book

### Reviews API
- POST `/api/books/{bookId}/reviews` – add review to a book
- GET `/api/books/{bookId}/reviews` – get reviews for a book

## Validation and Error Handling
- Request validation using Jakarta Validation
- Custom exceptions: NotFoundException, BadRequestException
- Global exception handling using `GlobalExceptionHandler`
- Unified error response using `ApiError`

## Database
- PostgreSQL is used as the database
- JDBC Template is used for database operations

## How to Run the Project
1. Create a PostgreSQL database
2. Configure database connection in `application.properties`
3. Run `LibraryliteApiApplication`
4. Test endpoints using Postman

## Project Structure
aida.librarylite_api
├── controller
│   ├── BookController
│   ├── ReviewController
│   └── HealthController
│
├── dto
│   ├── BookRequest
│   ├── BookResponse
│   └── ReviewRequest
│
├── exception
│   ├── ApiError
│   ├── BadRequestException
│   ├── NotFoundException
│   └── GlobalExceptionHandler
│
├── model
│   ├── Book
│   ├── BookBase
│   ├── EBook
│   ├── PrintedBook
│   ├── BookFactory
│   └── Review
│
├── patterns
│   ├── AppLogger
│   └── ReviewBuilder
│
├── repository
│   └── ReviewRepository
│
├── service
│   ├── BookService
│   └── ReviewService
│
└── LibraryliteApiApplication


## SCREENSHOTS

1. Health Check Endpoint (GET /health)
   ![1-health.jpg](screenshots/1-health.jpg)
2. Spring Boot Application Running
   ![applicationstartup.jpg](screenshots/applicationstartup.jpg)
3. Create Book (POST /api/books)
   ![createbook.jpg](screenshots/createbook.jpg)
4. Get All Books (GET /api/books)
  ![getbooks.jpg](screenshots/getbooks.jpg)
5. Get Book by ID – Not Found (404)
   ![booknotfound.jpg](screenshots/booknotfound.jpg)
6. Create Review for Book (POST /api/books/{id}/reviews)
   ![createreview.jpg](screenshots/createreview.jpg)
7. Get Reviews by Book ID (GET /api/books/{id}/reviews)
   ![getreviews.jpg](screenshots/getreviews.jpg)


## UML DIAGRAM
Spring Boot REST API Architecture Diagram
![diagram.png](diagram/diagram.png)
