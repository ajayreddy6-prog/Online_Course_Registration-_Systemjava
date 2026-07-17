package com.example.courseregistration.controller;

import com.example.courseregistration.model.Course;
import com.example.courseregistration.model.Enrollment;
import com.example.courseregistration.model.Student;
import com.example.courseregistration.repository.CourseRepository;
import com.example.courseregistration.repository.EnrollmentRepository;
import com.example.courseregistration.repository.StudentRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public ApiController(StudentRepository studentRepository, CourseRepository courseRepository, EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    // --- Authentication ---

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody Student student, HttpSession session) {
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email already registered."));
        }
        student.setRole("STUDENT"); // Default role
        Student savedStudent = studentRepository.save(student);
        session.setAttribute("currentUser", savedStudent);
        return ResponseEntity.ok(savedStudent);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials, HttpSession session) {
        String email = credentials.get("email");
        String password = credentials.get("password");

        Optional<Student> studentOpt = studentRepository.findByEmail(email);
        if (studentOpt.isEmpty() || !studentOpt.get().getPassword().equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Invalid credentials. Please verify email and password."));
        }

        Student student = studentOpt.get();
        session.setAttribute("currentUser", student);
        return ResponseEntity.ok(student);
    }

    @PostMapping("/auth/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok(Map.of("message", "Logged out successfully."));
    }

    @GetMapping("/auth/me")
    public ResponseEntity<?> getCurrentUser(HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Not logged in"));
        }
        return ResponseEntity.ok(user);
    }

    // --- Courses ---

    @GetMapping("/courses")
    public ResponseEntity<List<Course>> getCourses() {
        return ResponseEntity.ok(courseRepository.findAll());
    }

    @PostMapping("/courses")
    public ResponseEntity<?> addCourse(@RequestBody Course course, HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", "Access denied. Admin only."));
        }
        if (courseRepository.findByCode(course.getCode()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Course code already exists."));
        }
        if (course.getTotalSeats() == null) {
            course.setTotalSeats(40);
        }
        if (course.getSeatsAvailable() == null) {
            course.setSeatsAvailable(course.getTotalSeats());
        }
        Course saved = courseRepository.save(course);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/courses/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id, @RequestBody Course courseDetails, HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", "Access denied. Admin only."));
        }

        Optional<Course> courseOpt = courseRepository.findById(id);
        if (courseOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Course course = courseOpt.get();
        course.setName(courseDetails.getName());
        course.setInstructor(courseDetails.getInstructor());
        course.setSchedule(courseDetails.getSchedule());
        course.setLocation(courseDetails.getLocation());
        course.setCredits(courseDetails.getCredits());
        
        if (courseDetails.getTotalSeats() != null) {
            int difference = courseDetails.getTotalSeats() - course.getTotalSeats();
            course.setTotalSeats(courseDetails.getTotalSeats());
            course.setSeatsAvailable(course.getSeatsAvailable() + difference);
        }

        Course updated = courseRepository.save(course);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/courses/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id, HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", "Access denied. Admin only."));
        }

        if (courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
            return ResponseEntity.ok(Map.of("message", "Course deleted successfully."));
        }
        return ResponseEntity.notFound().build();
    }

    // --- Enrollments ---

    @GetMapping("/enrollments/{student_id}")
    public ResponseEntity<?> getStudentEnrollments(@PathVariable Long student_id, HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Not logged in"));
        }
        if (!user.getId().equals(student_id) && !"ADMIN".equals(user.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", "Access denied. Can only view own courses."));
        }
        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(student_id);
        return ResponseEntity.ok(enrollments);
    }

    @PostMapping("/enrollments")
    @Transactional
    public ResponseEntity<?> registerForCourse(@RequestBody Map<String, Long> payload, HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Not logged in"));
        }

        Long studentId = payload.get("studentId");
        Long courseId = payload.get("courseId");

        if (studentId == null || courseId == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Missing studentId or courseId"));
        }

        if (!user.getId().equals(studentId) && !"ADMIN".equals(user.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", "Access denied. Can only register yourself."));
        }

        Optional<Student> studentOpt = studentRepository.findById(studentId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);

        if (studentOpt.isEmpty() || courseOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Student or Course not found"));
        }

        Student targetStudent = studentOpt.get();
        Course targetCourse = courseOpt.get();

        if (enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "You are already enrolled in this course."));
        }

        if (targetCourse.getSeatsAvailable() <= 0) {
            return ResponseEntity.badRequest().body(Map.of("message", "Course is full. Waitlist only."));
        }

        List<Enrollment> currentEnrollments = enrollmentRepository.findByStudentId(studentId);
        int currentCredits = currentEnrollments.stream().mapToInt(e -> e.getCourse().getCredits()).sum();
        if (currentCredits + targetCourse.getCredits() > 18) {
            return ResponseEntity.badRequest().body(Map.of("message", "Enrollment failed. Total credits would exceed the 18.0 maximum limit."));
        }

        targetCourse.setSeatsAvailable(targetCourse.getSeatsAvailable() - 1);
        courseRepository.save(targetCourse);

        Enrollment enrollment = new Enrollment(targetStudent, targetCourse);
        Enrollment saved = enrollmentRepository.save(enrollment);

        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/enrollments/{id}")
    @Transactional
    public ResponseEntity<?> dropCourse(@PathVariable Long id, HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Not logged in"));
        }

        Optional<Enrollment> enrollmentOpt = enrollmentRepository.findById(id);
        if (enrollmentOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Enrollment enrollment = enrollmentOpt.get();
        if (!enrollment.getStudent().getId().equals(user.getId()) && !"ADMIN".equals(user.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", "Access denied. Cannot drop other students' courses."));
        }

        Course course = enrollment.getCourse();
        course.setSeatsAvailable(course.getSeatsAvailable() + 1);
        courseRepository.save(course);

        enrollmentRepository.delete(enrollment);

        return ResponseEntity.ok(Map.of("message", "Course dropped successfully."));
    }

    // --- Student Profile ---

    @PutMapping("/students/{id}")
    public ResponseEntity<?> updateStudentProfile(@PathVariable Long id, @RequestBody Map<String, String> payload, HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Not logged in"));
        }

        if (!user.getId().equals(id) && !"ADMIN".equals(user.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", "Access denied."));
        }

        Optional<Student> studentOpt = studentRepository.findById(id);
        if (studentOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Student student = studentOpt.get();
        if (payload.containsKey("name")) {
            student.setName(payload.get("name"));
        }
        if (payload.containsKey("password") && payload.get("password") != null && !payload.get("password").isBlank()) {
            student.setPassword(payload.get("password"));
        }

        Student updated = studentRepository.save(student);
        
        if (user.getId().equals(id)) {
            session.setAttribute("currentUser", updated);
        }

        return ResponseEntity.ok(updated);
    }
}
