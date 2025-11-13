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

---

## 🚀 Deploying to GitHub

Follow the steps below to push this project to your GitHub account:

### Step 1: Initialize Git Repository

Open a terminal in the project directory and run:

```bash
cd "D:\VSCode Spring Projects\grade-submission-project"
git init
```

### Step 2: Create .gitignore File

Create a `.gitignore` file in the project root with the following content:

```
# Maven
target/
pom.xml.tag
pom.xml.releaseBackup
pom.xml.versionsBackup
pom.xml.next
release.properties
dependency-reduced-pom.xml
buildNumber.properties
.mvn/timing.properties
.mvn/wrapper/maven-wrapper.jar

# IDE
.idea/
*.iml
*.iws
*.ipr
.vscode/
.classpath
.project
.settings/
bin/
*.swp
*.swo
*~

# OS
.DS_Store
Thumbs.db

# Logs
*.log
```

### Step 3: Add All Files

```bash
git add .
```

### Step 4: Create Initial Commit

```bash
git commit -m "Initial commit: Grade Submission System with JWT authentication"
```

### Step 5: Create Repository on GitHub

1. Go to [GitHub.com](https://github.com) and sign in
2. Click the **"+"** icon in the top right corner
3. Select **"New repository"**
4. Enter repository name: `grade-submission-system` (or any name you prefer)
5. Choose **Public** or **Private**
6. **DO NOT** initialize with README, .gitignore, or license (we already have these)
7. Click **"Create repository"**

### Step 6: Connect Local Repository to GitHub

GitHub will show you commands. Use these (replace `YOUR_USERNAME` with your GitHub username):

```bash
git remote add origin https://github.com/YOUR_USERNAME/grade-submission-system.git
git branch -M main
git push -u origin main
```

### Step 7: Enter Credentials

When prompted:
- **Username**: Your GitHub username
- **Password**: Use a **Personal Access Token** (not your GitHub password)

**To create a Personal Access Token:**
1. Go to GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
2. Click "Generate new token (classic)"
3. Give it a name and select scopes: `repo` (full control of private repositories)
4. Click "Generate token"
5. Copy the token and use it as your password

### Alternative: Using SSH

If you prefer SSH:

```bash
git remote add origin git@github.com:YOUR_USERNAME/grade-submission-system.git
git branch -M main
git push -u origin main
```

### Step 8: Verify

Go to your GitHub repository page and verify all files are uploaded.

## 📸 Screenshots

Consider adding screenshots of your application to make the README more attractive:
- Dashboard view
- Students page
- Courses page
- Grades page

## 🎯 Future Enhancements

- [ ] Add unit and integration tests
- [ ] Implement pagination for large datasets
- [ ] Add search and filter functionality
- [ ] Export grades to PDF/Excel
- [ ] Add email notifications
- [ ] Deploy to cloud platform (AWS, Heroku, etc.)

---

**Happy Coding! 🎉**
