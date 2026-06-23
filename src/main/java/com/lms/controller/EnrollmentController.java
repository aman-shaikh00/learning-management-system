package com.lms.controller;

import com.lms.dto.EnrollmentRequest;
import com.lms.entity.Student;
import com.lms.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping
    public Student enroll(
            @RequestBody EnrollmentRequest request) {

        return enrollmentService.enrollStudent(
                request
        );
    }
}