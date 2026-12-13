package org.example.repository;

import org.example.domain.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {

    private static final List<Student> students = new ArrayList<>();
    private static long nextId = 1;

    static {
        students.add(new Student(nextId++, "Rahim Uddin", "rahim@university.edu", "01711000001", "CSE"));
        students.add(new Student(nextId++, "Karima Begum", "karima@university.edu", "01711000002", "EEE"));
        students.add(new Student(nextId++, "Tanvir Hasan", "tanvir@university.edu", "01711000003", "CSE"));
    }

    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public Optional<Student> findById(Long id) {
        return students.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public boolean existsById(Long id) {
        return findById(id).isPresent();
    }

    public Student save(Student student) {
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    public Student saveWithId(Long id, Student student) {
        if (existsById(id)) {
            throw new IllegalArgumentException("Student with id " + id + " already exists");
        }
        student.setId(id);
        students.add(student);
        if (id >= nextId) {
            nextId = id + 1;
        }
        return student;
    }

    public Optional<Student> update(Long id, Student updated) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                updated.setId(id);
                students.set(i, updated);
                return Optional.of(updated);
            }
        }
        return Optional.empty();
    }

    public boolean deleteById(Long id) {
        return students.removeIf(s -> s.getId().equals(id));
    }
}
