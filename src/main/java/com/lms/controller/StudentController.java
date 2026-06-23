package com.lms.controller;

import com.lms.dto.StudentRequest;
import com.lms.entity.Course;
import com.lms.entity.Student;
import com.lms.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public Student createStudent(
            @RequestBody StudentRequest request) {

        return studentService.createStudent(request);
    }

    @GetMapping
    public java.util.List<Student> getStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}/courses")
    public Set<Course> getStudentCourses(
            @PathVariable Long id) {

        return studentService
                .getStudent(id)
                .getCourses();
    }
}