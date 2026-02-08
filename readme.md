# Task Scheduler API

## 📌 Overview
Task Scheduler API is a Spring Boot-based REST application that allows users to create, retrieve, update, delete, and manage the status of scheduled tasks.

The project follows a layered architecture (Controller → Service → Repository) and demonstrates real-world backend development practices such as:
- RESTful API design
- CRUD operations
- Separation of concerns
- JPA/Hibernate usage
- Clean and maintainable project structure

---

## 🛠️ Tech Stack
- **Java 17**
- **Spring Boot**
- **Spring Web (REST APIs)**
- **Spring Data JPA**
- **H2 Database (in-memory)** 
- **Maven**
- **Postman (for API testing)**

---

## 📁 Project Structure

task-scheduler
│── src
│ ├── main
│ │ ├── java
│ │ │ └── com.example.taskscheduler
│ │ │ ├── controller
│ │ │ │ └── TaskController.java
│ │ │ ├── service
│ │ │ │ └── TaskService.java
│ │ │ ├── repository
│ │ │ │ └── TaskRepository.java
│ │ │ ├── model
│ │ │ │ └── Task.java
│ │ │ └── TaskSchedulerApplication.java
│ │ └── resources
│ │ └── application.properties
│── pom.xml
│── README.md


---

## 🚀 How to Run the Application

### Option 1 — Using IntelliJ
1. Open the project in **IntelliJ IDEA**
2. Let Maven download dependencies
3. Run:
   TaskSchedulerApplication.java


### Option 2 — Using Maven
From project root, run:
mvn spring-boot:run


### Application URL
Once started, access:
http://localhost:8080


---

## 🔗 API Endpoints

### ➤ Create a Task
**POST** `/tasks`

Example request body:
```json
{
  "title": "Complete assignment",
  "description": "Finish Spring Boot project",
  "dueDate": "2026-02-10"
}
➤ Get All Tasks
GET /tasks

➤ Update Task Details
PUT /tasks/{id}

Example:

PUT /tasks/1
➤ Update Task Status ✅
PATCH /tasks/{id}/status

Example request body:

{
  "status": "COMPLETED"
}
Valid transitions:

PENDING → IN_PROGRESS

IN_PROGRESS → COMPLETED

➤ Delete a Task
DELETE /tasks/{id}

Example:

DELETE /tasks/1
✅ Features Implemented
RESTful APIs

Full CRUD operations

Separate endpoint for updating only task status

Layered architecture (Controller → Service → Repository)

JPA entity mapping

Automatic timestamps (createdAt, updatedAt)

Clean and professional project structure

🧪 Testing
You can test the APIs using:

Postman

cURL

Browser (for GET requests)

✍️ Author
Shrish Mishra
Java Backend Developer

📎 Notes
This project is for learning and demonstration purposes.

Can be extended with authentication, logging, and MySQL persistence.