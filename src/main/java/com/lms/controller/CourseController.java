package com.lms.controller;

import com.lms.dto.CourseRequest;
import com.lms.entity.Course;
import com.lms.entity.Student;
import com.lms.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public Course createCourse(
            @RequestBody CourseRequest request) {

        return courseService.createCourse(request);
    }

    @GetMapping
    public java.util.List<Course> getCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}/students")
    public Set<Student> getCourseStudents(
            @PathVariable Long id) {

        return courseService
                .getCourse(id)
                .getStudents();
    }
}