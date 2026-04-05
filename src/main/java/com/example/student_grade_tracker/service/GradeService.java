package com.example.student_grade_tracker.service;

import com.example.student_grade_tracker.model.Grade;
import com.example.student_grade_tracker.repository.GradeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeService {

    private final GradeRepository gradeRepository;

    public GradeService(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    public Grade getGradeById(Long id) {
        return gradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grade not found with id: " + id));
    }

    public List<Grade> getGradesByStudent(Long studentId) {
        return gradeRepository.findByStudentId(studentId);
    }

    public List<Grade> getGradesByCourse(Long courseId) {
        return gradeRepository.findByCourseId(courseId);
    }

    public void saveGrade(Grade grade) {
        gradeRepository.save(grade);
    }

    public void updateGrade(Long id, Grade updatedGrade) {
        Grade existing = getGradeById(id);
        existing.setStudent(updatedGrade.getStudent());
        existing.setCourse(updatedGrade.getCourse());
        existing.setScore(updatedGrade.getScore());
        gradeRepository.save(existing);
    }

    public void deleteGrade(Long id) {
        gradeRepository.deleteById(id);
    }

    // Business logic: calculate average for a student
    public double calculateStudentAverage(Long studentId) {
        List<Grade> grades = gradeRepository.findByStudentId(studentId);
        if (grades.isEmpty()) return 0;
        return grades.stream()
                .mapToDouble(Grade::getScore)
                .average()
                .orElse(0);
    }
}
