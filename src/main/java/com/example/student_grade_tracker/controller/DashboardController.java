package com.example.student_grade_tracker.controller;

import com.example.student_grade_tracker.service.CourseService;
import com.example.student_grade_tracker.service.GradeService;
import com.example.student_grade_tracker.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final StudentService studentService;
    private final CourseService courseService;
    private final GradeService gradeService;

    public DashboardController(StudentService studentService,
                               CourseService courseService,
                               GradeService gradeService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.gradeService = gradeService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalStudents", studentService.getAllStudents().size());
        model.addAttribute("totalCourses", courseService.getAllCourses().size());
        model.addAttribute("totalGrades", gradeService.getAllGrades().size());
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("gradeService", gradeService);
        return "dashboard";
    }
}