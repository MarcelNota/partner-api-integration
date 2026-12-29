# 🚀 Partner API Integration

A Java backend application built with Spring Boot that demonstrates how to integrate with an external REST API using Spring's `RestClient`.

The application consumes the [JSONPlaceholder API](https://jsonplaceholder.typicode.com), retrieves post resources, handles external API failures, and provides standardized HTTP error responses.

This project demonstrates practical backend engineering concepts, including REST API integration, layered architecture, exception handling, dependency injection, and automated testing.

## ✨ Key Features

- Integration with an external REST API using Spring `RestClient`.
- Layered architecture separating controllers, services, and external API clients.
- Centralized exception handling using `@RestControllerAdvice`.
- Custom exception handling for external API client errors, server errors, and connection failures.
- Standardized error response structure.
- Automated unit and integration tests.
- External API behavior testing using `MockRestServiceServer`.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 4.2.0 | Backend framework |
| Spring Web MVC | REST API development |
| Spring RestClient | External REST API communication |
| Maven | Dependency and build management |
| JUnit 5 | Automated testing |
| Mockito | Unit testing and mocking |
| MockRestServiceServer | External API client testing |
| Git & GitHub | Version control |

## 🏗️ Application Architecture

The application follows a layered architecture to separate responsibilities and improve maintainability.

```text
                 HTTP REQUEST
                      |
                      v
              +---------------+
              | PostController|
              +---------------+
                      |
                      v
              +---------------+
              |  PostService  |
              +---------------+
                      |
                      v
          +-----------------------+
          |  JsonPlaceholderClient|
          +-----------------------+
                      |
                      v
              +---------------+
              | External REST |
              |      API      |
              +---------------+
                      |
                      v
               JSON RESPONSE

       GlobalExceptionHandler
       Centralized error handling
```

### Package Responsibilities

- **controller:** Exposes REST endpoints and handles incoming HTTP requests.
- **service:** Contains application logic and coordinates operations.
- **client:** Handles communication with the external API.
- **config:** Configures the `RestClient` bean.
- **dto:** Defines data transfer objects for API responses.
- **exception:** Contains custom exceptions and centralized exception handling.

## 🔌 API Endpoint

The application exposes the following endpoint:

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/posts/{id}` | Retrieves a post from the external JSONPlaceholder API. |

### Example Request

```http
GET http://localhost:8080/api/posts/1
```

### Example Successful Response

**HTTP Status:** `200 OK`

```json
{
  "userId": 1,
  "id": 1,
  "title": "Example post title",
  "body": "Example post content."
}
```

## ⚠️ Error Handling

The application implements centralized exception handling to translate different failure scenarios into appropriate HTTP responses.

| Scenario | HTTP Status | Handling |
|---|---|---|
| Post not found | 404 Not Found | Converts the external 404 into a custom application exception. |
| External API client error | Original 4xx | Preserves the original client error status. |
| External API server error | 502 Bad Gateway | Indicates a failure in the upstream API. |
| External API connection failure | 502 Bad Gateway | Indicates that communication with the external API failed. |
| Unexpected internal error | 500 Internal Server Error | Handles unexpected application failures. |

### Standardized Error Response

```json
{
  "timestamp": "2026-12-22T13:29:36.461Z",
  "status": 502,
  "error": "Bad Gateway",
  "message": "Could not establish communication with the external API.",
  "path": "/api/posts/9999"
}
```

## 📁 Project Structure

```text
partner-api-integration/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/marcelnota/mz/partner_api_integration/
│   │           │
│   │           ├── client/
│   │           │   └── JsonPlaceholderClient.java
│   │           │
│   │           ├── config/
│   │           │   └── RestClientConfig.java
│   │           │
│   │           ├── controller/
│   │           │   └── PostController.java
│   │           │
│   │           ├── dto/
│   │           │   ├── error/
│   │           │   │   └── ErrorResponse.java
│   │           │   └── external/
│   │           │       └── PostResponse.java
│   │           │
│   │           ├── exception/
│   │           │   ├── ExternalApiClientException.java
│   │           │   ├── ExternalApiConnectionException.java
│   │           │   ├── ExternalApiServerException.java
│   │           │   ├── GlobalExceptionHandler.java
│   │           │   └── PostNotFoundException.java
│   │           │
│   │           ├── service/
│   │           │   └── PostService.java
│   │           │
│   │           └── PartnerApiIntegrationApplication.java
│   │
│   └── test/
│       └── java/
│           └── com/marcelnota/mz/partner_api_integration/
│               ├── client/
│               │   └── JsonPlaceholderClientTest.java
│               │
│               ├── service/
│               │   └── PostServiceTest.java
│               │
│               └── PartnerApiIntegrationApplicationTests.java
│
├── pom.xml
└── README.md
```

## ⚙️ Getting Started

### Prerequisites

Make sure you have the following installed:

- Java 21 or higher
- Maven 3.9 or higher
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/MarcelNota/partner-api-integration.git
```

### 2. Navigate to the Project Directory

```bash
cd partner-api-integration
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

### 4. Test the Endpoint

Send a GET request using Postman or another HTTP client:

```http
GET http://localhost:8080/api/posts/1
```

## 🧪 Automated Testing

The project includes automated tests covering the external API client, service layer, and application context.

Run the complete test suite:

```bash
mvn clean test
```

### Test Coverage

- Successful external API response.
- External API client errors.
- External API server errors.
- External API connection failures.
- Conversion of external 404 errors into application-specific exceptions.
- Exception propagation and HTTP error handling.

**Latest test execution:**

```text
Tests run: 9
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

## 📌 Engineering Practices Demonstrated

- Layered application architecture.
- Separation of concerns.
- Dependency Injection and Inversion of Control.
- REST API integration.
- Custom exception design.
- Centralized exception handling.
- HTTP status code management.
- Automated testing and mocking.
- Maintainable and reusable application components.

## 👨‍💻 Author

**Marcel Nota**

Backend Engineer | API Integration | FinTech & Payments

- GitHub: [MarcelNota](https://github.com/MarcelNota)
- LinkedIn: [Marcel Nota](https://www.linkedin.com/in/marcelnota/)
- Portfolio: [marcelnota.onrender.com](https://portfolio-marcelnota.onrender.com)

---

*Built to demonstrate practical Java backend development and external REST API integration skills.*