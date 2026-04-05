# Student Grade Tracker

A full-stack web application for managing students, courses, and grades built with **Spring Boot**, **Thymeleaf**, and **MySQL**.

## Features

- **Student Management** — Add, edit, and delete students with email validation and duplicate detection
- **Course Management** — Create and manage courses with unique course codes and credit hours
- **Grade Tracking** — Assign scores (0–100) to students per course with automatic letter grade calculation
- **Dashboard** — Overview page showing total students, courses, and grades with per-student averages
- **Student Reports** — Detailed grade breakdown per student with calculated average score
- **Input Validation** — Server-side validation using Jakarta Bean Validation (email format, required fields, score range)
- **Reusable UI Components** — Thymeleaf fragments for consistent navigation across all pages

## Architecture

The application follows a layered architecture pattern:

```
Browser → Controller → Service → Repository → Database
```

- **Model Layer** — JPA entities (`Student`, `Course`, `Grade`) mapped to MySQL tables with relationships (`@ManyToOne`)
- **Repository Layer** — Spring Data JPA interfaces with auto-generated queries and custom finder methods
- **Service Layer** — Business logic including duplicate checks, average calculations, and data transformations
- **Controller Layer** — Spring MVC controllers handling GET/POST requests, form binding, and validation
- **View Layer** — Thymeleaf HTML templates with Bootstrap 5 for responsive styling

## Tech Stack

- Java 17+
- Spring Boot 3.x
- Spring Data JPA
- Thymeleaf
- MySQL (MariaDB compatible)
- Bootstrap 5
- Maven

## Prerequisites

- JDK 17 or higher
- MySQL or MariaDB (e.g., via XAMPP)
- Maven (or use the included Maven wrapper)

## Setup

1. Clone the repository:
```bash
git clone https://github.com/EzzineMontahe/student-grade-tracker.git
cd student-grade-tracker
```

2. Create a MySQL database:
```sql
CREATE DATABASE student_grade_tracker;
```

3. Configure `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_grade_tracker
spring.datasource.username=root
spring.datasource.password=
```

4. Run the application:
```bash
./mvnw spring-boot:run
```

5. Open your browser at `http://localhost:8085`

## Screenshots

### Dashboard
Overview with statistics cards and student averages table.

### Grade Management
Add grades by selecting a student and course from dropdown menus, enter a score, and the letter grade is calculated automatically.

### Student Report
Detailed view of all grades for a specific student with their overall average.

## Project Structure

```
src/main/java/com/example/student_grade_tracker/
├── model/
│   ├── Student.java
│   ├── Course.java
│   └── Grade.java
├── repository/
│   ├── StudentRepository.java
│   ├── CourseRepository.java
│   └── GradeRepository.java
├── service/
│   ├── StudentService.java
│   ├── CourseService.java
│   └── GradeService.java
├── controller/
│   ├── DashboardController.java
│   ├── StudentController.java
│   ├── CourseController.java
│   └── GradeController.java
└── StudentGradeTrackerApplication.java

src/main/resources/
├── templates/
│   ├── navbar.html
│   ├── dashboard.html
│   ├── students/
│   ├── courses/
│   └── grades/
└── application.properties
```

## License

This project is open source and available for learning purposes.
