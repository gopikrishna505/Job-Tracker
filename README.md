# JobTracker – Job Application Tracking System

A backend application designed to help users organize and track their job applications in one place.

## Project Overview

JobTracker is a Java-based backend application developed using Spring Boot and MySQL. It provides a structured way to manage job application information through REST APIs, with JWT-based authentication.

## Technologies Used

- **Programming Language:** Java
- **Backend Framework:** Spring Boot
- **Database:** MySQL
- **ORM:** Spring Data JPA / Hibernate
- **Authentication:** Spring Security, JWT
- **Build Tool:** Maven
- **API Testing:** Postman
- **IDE:** Eclipse

## Project Modules

- **User Management:** User registration and authentication.
- **Application Management:** Manage job application information.
- **Company Management:** Maintain company-related information.
- **Notes Management:** Store notes related to applications.
- **Status History:** Maintain application status history.
- **Security:** JWT-based authentication and password encryption.

## Project Architecture

The application follows a layered architecture:

```text
Client
  |
  v
Controller Layer
  |
  v
Service Layer
  |
  v
Repository Layer
  |
  v
Entity Layer
  |
  v
MySQL Database
```

- **Controller:** Handles incoming HTTP requests.
- **Service:** Contains business logic.
- **Repository:** Handles database operations.
- **Entity:** Represents database tables.
- **DTO:** Transfers request and response data.
- **Security:** Handles authentication and authorization.

## Prerequisites

Make sure you have installed:

- Java 17 or compatible project JDK
- MySQL 8.0+
- Maven (or use the included Maven Wrapper)
- Eclipse IDE
- Postman

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/gopikrishna505/Job-Tracker.git
cd Job-Tracker
```

### 2. Create MySQL Database

```sql
CREATE DATABASE jobtracker;
```

### 3. Configure Application Properties

Copy the example configuration file:

```bash
cp src/main/resources/application-example.properties src/main/resources/application.properties
```

Open `application.properties` and configure your local MySQL username, password, and JWT settings.

**Note:** Never commit your actual database credentials or JWT secret to GitHub.

### 4. Run the Application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Or using Git Bash:

```bash
./mvnw spring-boot:run
```

The backend application runs at:

```text
http://localhost:2004
```

## API Testing

Use Postman to test the backend REST APIs.

Configure the request method, endpoint, headers, and JSON request body according to the API implementation.

## Repository

GitHub: https://github.com/gopikrishna505/Job-Tracker

## Author

Gopi Chappalli

