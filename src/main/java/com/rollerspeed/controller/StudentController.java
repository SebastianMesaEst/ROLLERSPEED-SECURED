package com.rollerspeed.controller;

import com.rollerspeed.model.Student;
import com.rollerspeed.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // Mostrar formulario de registro
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("student", new Student());
        return "students/register";
    }

    // Guardar estudiante
    @PostMapping("/save")
    @PreAuthorize("hasRole('ADMIN')")
    public String saveStudent(@ModelAttribute Student student) {
        repository.save(student);
        return "redirect:/students/list";
    }

    // Listar estudiantes
    @GetMapping("/list")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public String listStudents(Model model) {
        model.addAttribute("students", repository.findAll());
        return "students/list";
    }
}
