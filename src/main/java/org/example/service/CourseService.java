package org.example.service;

import org.example.domain.Course;
import org.example.exception.BadRequestException;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + id));
    }

    public boolean existsById(Long id) {
        return courseRepository.existsById(id);
    }

    public Course createCourse(Course course) {
        validate(course);
        if (course.getId() != null) {
            return courseRepository.saveWithId(course.getId(), course);
        }
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, Course course) {
        validate(course);
        return courseRepository.update(id, course)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + id));
    }

    public void deleteCourse(Long id) {
        if (!courseRepository.deleteById(id)) {
            throw new ResourceNotFoundException("Course not found with id " + id);
        }
    }

    private void validate(Course course) {
        if (course == null) {
            throw new BadRequestException("Course data is required");
        }
        if (course.getCourseCode() == null || course.getCourseCode().isBlank()) {
            throw new BadRequestException("Course code is required");
        }
        if (course.getCourseName() == null || course.getCourseName().isBlank()) {
            throw new BadRequestException("Course name is required");
        }
        if (course.getCredit() == null || course.getCredit() <= 0) {
            throw new BadRequestException("Course credit must be a positive number");
        }
    }
}
