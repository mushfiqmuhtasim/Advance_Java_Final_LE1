package org.example.repository;

import org.example.domain.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {

    private static final List<Course> courses = new ArrayList<>();
    private static long nextId = 1;

    static {
        courses.add(new Course(nextId++, "CSE101", "Introduction to Programming", 3, "Spring 2026"));
        courses.add(new Course(nextId++, "CSE201", "Data Structures", 3, "Spring 2026"));
        courses.add(new Course(nextId++, "EEE101", "Basic Electrical Engineering", 4, "Fall 2026"));
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public Optional<Course> findById(Long id) {
        return courses.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public boolean existsById(Long id) {
        return findById(id).isPresent();
    }

    public Course save(Course course) {
        course.setId(nextId++);
        courses.add(course);
        return course;
    }

    public Course saveWithId(Long id, Course course) {
        if (existsById(id)) {
            throw new IllegalArgumentException("Course with id " + id + " already exists");
        }
        course.setId(id);
        courses.add(course);
        if (id >= nextId) {
            nextId = id + 1;
        }
        return course;
    }

    public Optional<Course> update(Long id, Course updated) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                updated.setId(id);
                courses.set(i, updated);
                return Optional.of(updated);
            }
        }
        return Optional.empty();
    }

    public boolean deleteById(Long id) {
        return courses.removeIf(c -> c.getId().equals(id));
    }
}
