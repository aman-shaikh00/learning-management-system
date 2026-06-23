package com.lms.service;

import com.lms.dto.EnrollmentRequest;
import com.lms.entity.Course;
import com.lms.entity.Student;
import com.lms.repository.CourseRepository;
import com.lms.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public Student enrollStudent(
            EnrollmentRequest request) {

        Student student =
                studentRepository.findById(
                                request.getStudentId())
                        .orElseThrow();

        Course course =
                courseRepository.findById(
                                request.getCourseId())
                        .orElseThrow();

        student.getCourses().add(course);

        return studentRepository.save(student);
    }
}