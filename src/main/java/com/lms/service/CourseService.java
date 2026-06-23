package com.lms.service;

import com.lms.dto.CourseRequest;
import com.lms.entity.Course;
import com.lms.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public Course createCourse(
            CourseRequest request) {

        Course course =
                Course.builder()
                        .title(request.getTitle())
                        .description(request.getDescription())
                        .build();

        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow();
    }
}