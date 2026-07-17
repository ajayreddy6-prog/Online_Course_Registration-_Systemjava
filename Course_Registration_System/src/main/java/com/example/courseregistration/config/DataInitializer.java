package com.example.courseregistration.config;

import com.example.courseregistration.model.Course;
import com.example.courseregistration.model.Enrollment;
import com.example.courseregistration.model.Student;
import com.example.courseregistration.repository.CourseRepository;
import com.example.courseregistration.repository.EnrollmentRepository;
import com.example.courseregistration.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public DataInitializer(StudentRepository studentRepository, CourseRepository courseRepository, EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (studentRepository.count() == 0) {
            // Seed Students
            Student admin = new Student("Admin User", "admin@university.edu", "admin123", "ADMIN");
            Student student = new Student("John Doe", "student@university.edu", "student123", "STUDENT");
            
            studentRepository.save(admin);
            studentRepository.save(student);

            // Seed Courses
            Course c1 = new Course("CS101", "Introduction to Computing", "Dr. Alan Turing", "Mon, Wed • 10:00 AM - 11:30 AM", "Engineering Hall, RM 402", 12, 40, 3);
            Course c2 = new Course("BUS205", "Corporate Finance II", "Prof. Sarah Jenkins", "Tue, Thu • 2:00 PM - 3:30 PM", "Business Tower, RM 105", 0, 25, 4);
            Course c3 = new Course("ARC310", "Sustainable Urbanism", "Dr. Elena Rodriguez", "Friday • 9:00 AM - 1:00 PM", "Design Lab A", 5, 15, 5);
            Course c4 = new Course("CHE202", "Organic Chemistry II", "Dr. Marcus Vane", "Mon, Wed • 1:00 PM - 2:30 PM", "Science Park, Lab 3", 28, 50, 4);
            Course c5 = new Course("ENG240", "Victorian Literature", "Prof. Emily Bronte", "Tue, Thu • 11:00 AM - 12:30 PM", "Library Hall, RM 12", 15, 30, 3);
            Course c6 = new Course("CS440", "Network Security", "Dr. Kevin Mitnick", "Friday • 2:00 PM - 5:00 PM", "Cyber Lab B", 8, 20, 4);

            courseRepository.saveAll(Arrays.asList(c1, c2, c3, c4, c5, c6));

            // Pre-enroll student in CS101 and ENG240
            Enrollment e1 = new Enrollment(student, c1);
            Enrollment e2 = new Enrollment(student, c5);
            enrollmentRepository.save(e1);
            enrollmentRepository.save(e2);
            
            // Adjust seats for pre-enrollment
            c1.setSeatsAvailable(c1.getSeatsAvailable() - 1);
            c5.setSeatsAvailable(c5.getSeatsAvailable() - 1);
            courseRepository.save(c1);
            courseRepository.save(c5);
        }
    }
}
