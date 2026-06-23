package com.lms.service;

import com.lms.dto.StudentRequest;
import com.lms.entity.Student;
import com.lms.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public Student createStudent(
            StudentRequest request) {

        Student student =
                Student.builder()
                        .name(request.getName())
                        .email(request.getEmail())
                        .build();

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow();
    }
}