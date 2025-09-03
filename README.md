# Task Management Microservices System

## Project Description
Spring Boot microservices project for Islamic University of Gaza - Advanced Software Engineering Course (SDEV 4304)

## Technologies Used
- Spring Boot 3.2.4
- Spring Data JPA
- H2 Database
- REST APIs
- Maven

## Services
1. **Task Service** - Port 8080
2. **Team Service** - Port 8081

## How to Run
1. Clone the repository
2. Run `mvn clean install`
3. Start Team Service: `cd team-service && mvn spring-boot:run`
4. Start Task Service: `cd task-service && mvn spring-boot:run`

## API Examples
### Create Task
```http
POST /tasks HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "title": "Complete Project",
  "description": "Finish microservices implementation",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "deadline": "2024-12-15",
  "userId": 1
}
