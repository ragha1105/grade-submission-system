package com.ltp.gradesubmission;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ltp.gradesubmission.entity.Course;
import com.ltp.gradesubmission.entity.Student;
import com.ltp.gradesubmission.repository.CourseRepository;
import com.ltp.gradesubmission.repository.GradeRepository;
import com.ltp.gradesubmission.repository.StudentRepository;
import com.ltp.gradesubmission.service.CourseService;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class DataLoader implements CommandLineRunner {

    private StudentRepository studentRepository;
    private CourseRepository courseRepository;
    private GradeRepository gradeRepository;
    private JdbcTemplate jdbcTemplate;
    private CourseService courseService;

    @Override
    public void run(String... args) throws Exception {
        // Clear existing data (but NOT users - they are preserved)
        // Order matters: clear dependent tables first
        gradeRepository.deleteAll();
        jdbcTemplate.execute("DELETE FROM course_student"); // Clear join table
        studentRepository.deleteAll();
        courseRepository.deleteAll();
        
        // Reset H2 IDENTITY sequences so IDs start from 1
        jdbcTemplate.execute("ALTER TABLE student ALTER COLUMN id RESTART WITH 1");
        jdbcTemplate.execute("ALTER TABLE course ALTER COLUMN id RESTART WITH 1");
        jdbcTemplate.execute("ALTER TABLE grade ALTER COLUMN id RESTART WITH 1");

        // Create students with roll numbers
        List<Student> students = Arrays.asList(
            createStudent("Priya Joshi", "B21PH098"),
            createStudent("Myra Mehra", "B21CS099"),
            createStudent("Aarav Mishra", "B21ECE100"),
            createStudent("Advik Agarwal", "B21BME101"),
            createStudent("Sanvi Singh", "B21NANO102"),
            createStudent("Aditya Saini", "B21CPS103"),
            createStudent("Neha Verma", "B21PH104"),
            createStudent("Rohan Sharma", "B21CS105"),
            createStudent("Kavya Bhatia", "B21ECE106"),
            createStudent("Ishaan Malik", "B21BME107"),
            createStudent("Anaya Kapoor", "B21NANO108"),
            createStudent("Aarohi Desai", "B21CPS109"),
            createStudent("Siddharth Iyer", "B21PH110"),
            createStudent("Tanya Kulkarni", "B21CS111"),
            createStudent("Kabir Khanna", "B21ECE112"),
            createStudent("Rehan Qureshi", "B21BME113"),
            createStudent("Dia Narang", "B21NANO114"),
            createStudent("Manav Patel", "B21CPS115"),
            createStudent("Sneha Reddy", "B21PH116"),
            createStudent("Vivaan Saxena", "B21CS117")
        );

        studentRepository.saveAll(students);

        // Create courses
        List<Course> courses = Arrays.asList(
            createCourse("Programming and Algorithms", "CS101", "Introduction to programming concepts and algorithm design"),
            createCourse("Database systems", "CS201", "Fundamentals of database design and management"),
            createCourse("Computer Architecture", "CS301", "Study of computer system organization and design"),
            createCourse("Human Development", "HD101", "Understanding human growth and development"),
            createCourse("Linear Algebra", "MATH201", "Vector spaces, matrices, and linear transformations"),
            createCourse("Operating Systems", "CS302", "Principles and design of operating systems"),
            createCourse("Tele communication systems", "ECE301", "Fundamentals of telecommunication networks"),
            createCourse("Point of care devices", "BME401", "Medical devices for point-of-care applications"),
            createCourse("Nanosensors", "NANO301", "Design and applications of nanosensor technology"),
            createCourse("Cyber Physical Systems", "CPS401", "Integration of computing and physical processes")
        );

        courseRepository.saveAll(courses);

        // Enroll students in courses (some in 2 courses, some in 3 courses)
        enrollStudents(students, courses);

        System.out.println("Default data loaded successfully!");
        System.out.println("Students: " + studentRepository.count());
        System.out.println("Courses: " + courseRepository.count());
    }

    @Transactional
    public void enrollStudents(List<Student> students, List<Course> courses) {
        // Reload entities from database to ensure they're managed
        List<Student> managedStudents = (List<Student>) studentRepository.findAll();
        List<Course> managedCourses = (List<Course>) courseRepository.findAll();
        
        // Enroll each student in 2-3 courses
        for (int i = 0; i < managedStudents.size(); i++) {
            Student student = managedStudents.get(i);
            int numCourses = (i % 3 == 0) ? 3 : 2; // Every 3rd student gets 3 courses, others get 2
            
            // Distribute enrollments across different courses
            for (int j = 0; j < numCourses; j++) {
                int courseIndex = (i * 2 + j) % managedCourses.size();
                Course course = managedCourses.get(courseIndex);
                courseService.addStudentToCourse(student.getId(), course.getId());
            }
        }
    }

    private Student createStudent(String name, String rollNumber) {
        Student student = new Student();
        student.setName(name);
        student.setRollNumber(rollNumber);
        return student;
    }

    private Course createCourse(String subject, String code, String description) {
        Course course = new Course();
        course.setSubject(subject);
        course.setCode(code);
        course.setDescription(description);
        return course;
    }
}

