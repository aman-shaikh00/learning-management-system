# Learning Management System (LMS)

A RESTful Learning Management System (LMS) built using Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL. The application allows management of students, courses, and enrollments while demonstrating Many-to-Many relationships using JPA.

---

## Features

### Student Management

* Create Student
* View All Students

### Course Management

* Create Course
* View All Courses

### Enrollment Management

* Enroll Student in Course
* View Courses of a Student
* View Students Enrolled in a Course

### Database Relationships

* Many-to-Many Mapping
* Automatic Join Table Creation
* Enrollment Tracking

---

## Tech Stack

### Backend

* Java 17
* Spring Boot 3
* Spring Data JPA
* Hibernate

### Database

* PostgreSQL

### Utilities

* Lombok
* Validation

### Build Tool

* Maven

---

## Project Structure

```text
src/main/java/com/lms
│
├── controller
│   ├── StudentController.java
│   ├── CourseController.java
│   └── EnrollmentController.java
│
├── dto
│   ├── StudentRequest.java
│   ├── CourseRequest.java
│   └── EnrollmentRequest.java
│
├── entity
│   ├── Student.java
│   └── Course.java
│
├── repository
│   ├── StudentRepository.java
│   └── CourseRepository.java
│
├── service
│   ├── StudentService.java
│   ├── CourseService.java
│   └── EnrollmentService.java
│
└── LearningManagementSystemApplication.java
```

---

## Database Design

### students

| Column | Type    |
| ------ | ------- |
| id     | BIGINT  |
| name   | VARCHAR |
| email  | VARCHAR |

---

### courses

| Column      | Type    |
| ----------- | ------- |
| id          | BIGINT  |
| title       | VARCHAR |
| description | VARCHAR |

---

### enrollments

| Column     | Type   |
| ---------- | ------ |
| student_id | BIGINT |
| course_id  | BIGINT |

---

## Entity Relationship

```text
Student
    ↔
Course
```

### Many-to-Many Mapping

One Student can enroll in multiple Courses.

One Course can have multiple Students.

---

## JPA Mapping

### Student

```java
@ManyToMany
@JoinTable(
    name = "enrollments",
    joinColumns = @JoinColumn(name = "student_id"),
    inverseJoinColumns = @JoinColumn(name = "course_id")
)
private Set<Course> courses;
```

### Course

```java
@ManyToMany(mappedBy = "courses")
private Set<Student> students;
```

---

## API Endpoints

### Create Student

```http
POST /api/students
```

Request

```json
{
  "name":"Aman",
  "email":"aman@gmail.com"
}
```

Response

```json
{
  "id":1,
  "name":"Aman",
  "email":"aman@gmail.com"
}
```

---

### Get All Students

```http
GET /api/students
```

---

### Create Course

```http
POST /api/courses
```

Request

```json
{
  "title":"Java Programming",
  "description":"Core Java Fundamentals"
}
```

Response

```json
{
  "id":1,
  "title":"Java Programming",
  "description":"Core Java Fundamentals"
}
```

---

### Get All Courses

```http
GET /api/courses
```

---

### Enroll Student

```http
POST /api/enrollments
```

Request

```json
{
  "studentId":1,
  "courseId":1
}
```

---

### View Student Courses

```http
GET /api/students/{id}/courses
```

Example

```http
GET /api/students/1/courses
```

Response

```json
[
  {
    "id":1,
    "title":"Java Programming"
  },
  {
    "id":2,
    "title":"Spring Boot"
  }
]
```

---

### View Course Students

```http
GET /api/courses/{id}/students
```

Example

```http
GET /api/courses/2/students
```

Response

```json
[
  {
    "id":1,
    "name":"Aman"
  },
  {
    "id":2,
    "name":"Rahul"
  }
]
```

---

## PostgreSQL Configuration

### Create Database

```sql
CREATE DATABASE learning_management;
```

### application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/learning_management
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

---

## Running the Application

### Build

Windows

```powershell
.\mvnw.cmd clean install
```

Linux / Mac

```bash
./mvnw clean install
```

---

### Run

Windows

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / Mac

```bash
./mvnw spring-boot:run
```

---

## Sample PostgreSQL Data

### Students

```sql
INSERT INTO students(name,email)
VALUES
('Aman','aman@gmail.com'),
('Rahul','rahul@gmail.com');
```

### Courses

```sql
INSERT INTO courses(title,description)
VALUES
('Java Programming','Core Java Fundamentals'),
('Spring Boot','REST APIs and JPA');
```

### Enrollments

```sql
INSERT INTO enrollments(student_id,course_id)
VALUES
(1,1),
(1,2),
(2,2);
```

---

## Verification Queries

### Students

```sql
SELECT * FROM students;
```

### Courses

```sql
SELECT * FROM courses;
```

### Enrollments

```sql
SELECT * FROM enrollments;
```

Expected:

```text
 student_id | course_id
------------+----------
     1      |    1
     1      |    2
     2      |    2
```

---

## Screenshots

Suggested screenshots:

```text
01-create-student.png
02-create-student-2.png
03-create-course.png
04-create-course-2.png
05-get-students.png
06-get-courses.png
07-enroll-java.png
08-enroll-springboot.png
09-enroll-rahul.png
10-student-courses.png
11-course-students.png
12-students-table.png
13-courses-table.png
14-enrollments-table.png
```

---

## Skills Demonstrated

* Spring Boot REST APIs
* PostgreSQL
* Spring Data JPA
* Hibernate ORM
* Many-to-Many Mapping
* Join Tables
* DTO Pattern
* Service Layer Architecture
* Repository Pattern
* Enrollment Management
* JPA Relationships
* Maven

---

## What I Learned

* Many-to-Many Relationships
* @JoinTable Mapping
* Enrollment Management Systems
* Bidirectional Relationships
* Hibernate Join Tables
* Spring Boot Project Structure
* PostgreSQL Integration
* REST API Development

---

## Author

**Aman**

Java Backend Developer

Spring Boot | PostgreSQL | Hibernate | REST APIs
