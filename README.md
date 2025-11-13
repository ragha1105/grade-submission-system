# Grade Submission System

A comprehensive full-stack Spring Boot application for managing student grades with JWT authentication, REST API, and a modern web interface.

## 🚀 Features

- **🔐 JWT Authentication**: Secure token-based authentication system
- **📡 RESTful API**: Complete REST endpoints for Students, Courses, and Grades management
- **🌐 Web Interface**: User-friendly HTML interface built with Thymeleaf
- **💾 Database**: H2 in-memory database with Spring Data JPA
- **🛡️ Spring Security**: Comprehensive security implementation with custom filters
- **📊 Auto-Enrollment**: Students are automatically enrolled in courses on startup
- **✅ Data Validation**: Input validation using Bean Validation API
- **🎨 Modern UI**: Responsive design with clean, modern styling

## 🛠️ Technologies

- **Spring Boot** 2.7.2
- **Spring Security** with JWT
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Thymeleaf** (for web templates)
- **Lombok** (for reducing boilerplate code)
- **Java** 17
- **Maven** (for dependency management)

## 📋 Prerequisites

Before running this application, ensure you have:

- **Java 17** or higher installed
- **Maven 3.6+** installed (or use the included Maven Wrapper)
- **Git** installed (for version control)

## 🏃 Getting Started

### 1. Clone or Download the Project

If you have the project files, navigate to the project directory:

```bash
cd grade-submission-project
```

### 2. Run the Application

**On Windows:**
```bash
.\mvnw.cmd spring-boot:run
```

**On Linux/Mac:**
```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

### 3. Access the Application

- **Web Interface**: Open your browser and go to `http://localhost:8080`
- **H2 Console**: Access at `http://localhost:8080/h2` (JDBC URL: `jdbc:h2:mem:grade-submission`, Username: `sa`, Password: leave empty)

## 📖 Usage Guide

### Web Interface

1. **Register a New User**:
   - Go to `http://localhost:8080/register`
   - Enter a username and password
   - Click "Register"

2. **Login**:
   - Go to `http://localhost:8080/`
   - Enter your credentials
   - You'll be redirected to the dashboard

3. **Manage Data**:
   - **Dashboard**: View statistics (total students, courses, grades)
   - **Students**: Add, view, delete students, and enroll them in courses
   - **Courses**: Add, view, delete courses, and see enrolled students
   - **Grades**: Add, view, delete grades (only for enrolled courses)

### Default Data

On application startup, the system automatically loads:
- **20 Students** with Indian names
- **10 Courses** covering various subjects
- **Auto-enrollments**: Each student is enrolled in 2-3 courses

**Note**: User accounts are preserved across restarts, but students, courses, and grades are reset.

### REST API

The REST API requires JWT authentication. Here's how to use it:

#### 1. Register a User (One-time)

```bash
curl -X POST http://localhost:8080/user/register \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password123"}'
```

#### 2. Authenticate and Get Token

```bash
curl -X POST http://localhost:8080/authenticate \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password123"}' \
  -i
```

Copy the `Authorization` header value from the response (it contains the JWT token).

#### 3. Use the Token in API Requests

```bash
# Get all students
curl http://localhost:8080/student/all \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"

# Get all courses
curl http://localhost:8080/course/all \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

## 📡 API Endpoints

### Authentication
- `POST /user/register` - Register a new user (public)
- `POST /authenticate` - Login and get JWT token (public)

### Students
- `GET /student/all` - Get all students
- `GET /student/{id}` - Get student by ID
- `POST /student` - Create a student
- `DELETE /student/{id}` - Delete a student
- `GET /student/{id}/courses` - Get enrolled courses for a student

### Courses
- `GET /course/all` - Get all courses
- `GET /course/{id}` - Get course by ID
- `POST /course` - Create a course
- `DELETE /course/{id}` - Delete a course
- `PUT /course/{courseId}/student/{studentId}` - Enroll student in course
- `GET /course/{id}/students` - Get enrolled students for a course

### Grades
- `GET /grade/all` - Get all grades
- `GET /grade/student/{studentId}/course/{courseId}` - Get grade
- `POST /grade/student/{studentId}/course/{courseId}` - Create/update grade
- `PUT /grade/student/{studentId}/course/{courseId}` - Update grade
- `DELETE /grade/student/{studentId}/course/{courseId}` - Delete grade
- `GET /grade/student/{studentId}` - Get student's grades
- `GET /grade/course/{courseId}` - Get course grades

## 📁 Project Structure

```
grade-submission-project/
├── src/
│   ├── main/
│   │   ├── java/com/ltp/gradesubmission/
│   │   │   ├── entity/          # JPA entities (Student, Course, Grade, User)
│   │   │   ├── repository/      # Data repositories
│   │   │   ├── service/         # Business logic layer
│   │   │   ├── web/             # REST controllers and web controllers
│   │   │   ├── security/       # Security configuration and filters
│   │   │   ├── validation/     # Custom validators
│   │   │   └── exception/      # Exception handling
│   │   └── resources/
│   │       ├── templates/       # Thymeleaf HTML templates
│   │       ├── static/          # CSS and JavaScript files
│   │       └── application.properties
│   └── test/                    # Unit tests
├── pom.xml                      # Maven configuration
├── mvnw                         # Maven wrapper (Unix)
├── mvnw.cmd                     # Maven wrapper (Windows)
└── README.md                    # This file
```

## 🔒 Security

- JWT tokens expire after **2 hours**
- All API endpoints (except `/user/register` and `/authenticate`) require authentication
- Web pages are accessible, but API calls require JWT tokens stored in browser localStorage
- Passwords are encrypted using BCrypt

## 🧪 Testing

Run the test suite:

```bash
.\mvnw.cmd test
```

## 📝 Notes

- The application uses an **in-memory H2 database**, so data is lost when the application stops
- User accounts are **preserved** across restarts
- Students, courses, and grades are **reset** on each application start
- IDs start from **1** on each restart

## 🤝 Contributing

This is a portfolio project. Feel free to fork and modify as needed.

## 📄 License

This project is part of a Spring Boot bootcamp course.

## 👨‍💻 Author

Created as part of Spring Boot learning journey.
