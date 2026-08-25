# Course Service

Course Service is a microservice responsible for managing course-related data in the Student Management Microservices project.

It has its own independent database and is registered with Eureka Server for service discovery.

## 🏗️ Architecture

```text
                    Eureka Server
                       :8761
                          |
                          |
                   Course Service
                       :8083
                          |
                          |
                     course_db

Course Service registers itself with Eureka Server and manages its own course database.

🚀 Technologies Used
Java 21
Spring Boot
Spring Data JPA
PostgreSQL
Spring Cloud Netflix Eureka Client
Maven
Lombok
📌 Features
Create course
Get all courses
Get course by ID
Update course
Delete course
Independent course database
Service registration with Eureka
Service discovery through Eureka
⚙️ Configuration

The Course Service runs on:

http://localhost:8083

The Eureka Server runs on:

http://localhost:8761

The Course Service registers itself with Eureka Server.

🗄️ Database

Course Service has its own independent database:

Course Service
      ↓
  course_db

Course Service manages its own course data and does not directly access the Student Service database.

🔗 Service Communication

Course Service can be discovered through Eureka Server.

Course Service
      |
      | Register
      ↓
Eureka Server
    :8761

Other microservices can communicate with Course Service through service discovery.

📡 APIs
Create Course
POST /api/courses
Get All Courses
GET /api/courses
Get Course By ID
GET /api/courses/{id}
Update Course
PUT /api/courses/{id}
Delete Course
DELETE /api/courses/{id}
▶️ How to Run
1. Start Eureka Server

Start the Eureka Server first.

http://localhost:8761
2. Start Course Service

Run the Course Service application.

The service will register itself with Eureka.

3. Verify Eureka Dashboard

Visit:

http://localhost:8761

You should see:

COURSE-SERVICE
