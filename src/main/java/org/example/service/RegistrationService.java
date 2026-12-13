package org.example.service;

import org.example.domain.Registration;
import org.example.exception.BadRequestException;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public RegistrationService(RegistrationRepository registrationRepository,
                               StudentService studentService,
                               CourseService courseService) {
        this.registrationRepository = registrationRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    public Registration getRegistrationById(Long id) {
        return registrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found with id " + id));
    }

    public Registration createRegistration(Registration registration) {
        validate(registration);
        boolean duplicate = registrationRepository.findAll().stream()
                .anyMatch(r -> r.getStudentId().equals(registration.getStudentId())
                        && r.getCourseId().equals(registration.getCourseId()));
        if (duplicate) {
            throw new BadRequestException("Student " + registration.getStudentId()
                    + " is already registered for course " + registration.getCourseId());
        }
        applyDefaults(registration);
        if (registration.getId() != null) {
            return registrationRepository.saveWithId(registration.getId(), registration);
        }
        return registrationRepository.save(registration);
    }

    public Registration updateRegistration(Long id, Registration registration) {
        validate(registration);
        applyDefaults(registration);
        return registrationRepository.update(id, registration)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found with id " + id));
    }

    public void deleteRegistration(Long id) {
        if (!registrationRepository.deleteById(id)) {
            throw new ResourceNotFoundException("Registration not found with id " + id);
        }
    }

    private void validate(Registration registration) {
        if (registration == null) {
            throw new BadRequestException("Registration data is required");
        }
        if (registration.getStudentId() == null || !studentService.existsById(registration.getStudentId())) {
            throw new BadRequestException("A valid existing studentId is required");
        }
        if (registration.getCourseId() == null || !courseService.existsById(registration.getCourseId())) {
            throw new BadRequestException("A valid existing courseId is required");
        }
    }

    private void applyDefaults(Registration registration) {
        if (registration.getRegistrationDate() == null) {
            registration.setRegistrationDate(LocalDate.now());
        }
        if (registration.getStatus() == null || registration.getStatus().isBlank()) {
            registration.setStatus("PENDING");
        }
    }
}
