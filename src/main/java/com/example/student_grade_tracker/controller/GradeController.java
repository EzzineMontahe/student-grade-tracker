package com.example.student_grade_tracker.controller;

import com.example.student_grade_tracker.model.Grade;
import com.example.student_grade_tracker.service.CourseService;
import com.example.student_grade_tracker.service.GradeService;
import com.example.student_grade_tracker.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/grades")
public class GradeController {

    private final GradeService gradeService;
    private final StudentService studentService;
    private final CourseService courseService;

    public GradeController(GradeService gradeService,
                           StudentService studentService,
                           CourseService courseService) {
        this.gradeService = gradeService;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping
    public String listGrades(Model model) {
        model.addAttribute("grades", gradeService.getAllGrades());
        return "grades/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("grade", new Grade());
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("courses", courseService.getAllCourses());
        return "grades/form";
    }

    @PostMapping
    public String saveGrade(@Valid @ModelAttribute("grade") Grade grade,
                            BindingResult result,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("students", studentService.getAllStudents());
            model.addAttribute("courses", courseService.getAllCourses());
            return "grades/form";
        }
        try {
            gradeService.saveGrade(grade);
            redirectAttributes.addFlashAttribute("success", "Grade added successfully!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/grades";
    }

    @GetMapping("/delete/{id}")
    public String deleteGrade(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        gradeService.deleteGrade(id);
        redirectAttributes.addFlashAttribute("success", "Grade deleted successfully!");
        return "redirect:/grades";
    }

    // View grades for a specific student with their average
    @GetMapping("/student/{id}")
    public String studentReport(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        model.addAttribute("grades", gradeService.getGradesByStudent(id));
        model.addAttribute("average", gradeService.calculateStudentAverage(id));
        return "grades/student-report";
    }
}