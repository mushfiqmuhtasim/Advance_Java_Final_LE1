package org.example.service;

import org.example.domain.Student;
import org.example.exception.BadRequestException;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }

    public boolean existsById(Long id) {
        return studentRepository.existsById(id);
    }

    public Student createStudent(Student student) {
        validate(student);
        if (student.getId() != null) {
            return studentRepository.saveWithId(student.getId(), student);
        }
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student student) {
        validate(student);
        return studentRepository.update(id, student)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.deleteById(id)) {
            throw new ResourceNotFoundException("Student not found with id " + id);
        }
    }

    private void validate(Student student) {
        if (student == null) {
            throw new BadRequestException("Student data is required");
        }
        if (isBlank(student.getName())) {
            throw new BadRequestException("Student name is required");
        }
        if (isBlank(student.getEmail()) || !student.getEmail().contains("@")) {
            throw new BadRequestException("A valid student email is required");
        }
        if (isBlank(student.getDepartment())) {
            throw new BadRequestException("Student department is required");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
