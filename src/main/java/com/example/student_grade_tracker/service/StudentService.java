package com.example.student_grade_tracker.service;

import com.example.student_grade_tracker.model.Student;
import com.example.student_grade_tracker.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor injection - Spring automatically provides the Repository
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get one student by ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // Save a new student
    public void saveStudent(Student student) {
        // Business logic: check if email already exists
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("A student with this email already exists");
        }
        // Set enrollment date to today
        student.setEnrollmentDate(LocalDate.now());
        studentRepository.save(student);
    }

    // Update existing student
    public void updateStudent(Long id, Student updatedStudent) {
        Student existing = getStudentById(id);
        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        studentRepository.save(existing);
    }

    // Delete a student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}