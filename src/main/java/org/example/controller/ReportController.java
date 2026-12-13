package org.example.controller;

import org.example.domain.Course;
import org.example.domain.Registration;
import org.example.domain.Student;
import org.example.dto.CourseRegistrationReportDTO;
import org.example.dto.RegisteredCourseDTO;
import org.example.dto.StudentCourseReportDTO;
import org.example.service.CourseService;
import org.example.service.RegistrationService;
import org.example.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final StudentService studentService;
    private final CourseService courseService;
    private final RegistrationService registrationService;

    public ReportController(StudentService studentService,
                            CourseService courseService,
                            RegistrationService registrationService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.registrationService = registrationService;
    }

    @GetMapping("/course-registrations")
    public List<CourseRegistrationReportDTO> getCourseRegistrationReport() {
        List<CourseRegistrationReportDTO> report = new ArrayList<>();

        for (Registration registration : registrationService.getAllRegistrations()) {
            CourseRegistrationReportDTO dto = new CourseRegistrationReportDTO();
            dto.setRegistrationId(registration.getId());
            dto.setRegistrationDate(registration.getRegistrationDate());
            dto.setRegistrationStatus(registration.getStatus());
            dto.setStudentId(registration.getStudentId());
            dto.setCourseId(registration.getCourseId());

            if (studentService.existsById(registration.getStudentId())) {
                Student student = studentService.getStudentById(registration.getStudentId());
                dto.setStudentName(student.getName());
                dto.setStudentEmail(student.getEmail());
            }

            if (courseService.existsById(registration.getCourseId())) {
                Course course = courseService.getCourseById(registration.getCourseId());
                dto.setCourseCode(course.getCourseCode());
                dto.setCourseName(course.getCourseName());
                dto.setCourseCredit(course.getCredit());
            }

            report.add(dto);
        }
        return report;
    }

    @GetMapping("/students/{studentId}/courses")
    public StudentCourseReportDTO getStudentCourseReport(@PathVariable Long studentId) {
        Student student = studentService.getStudentById(studentId);

        List<Registration> studentRegistrations = registrationService.getAllRegistrations().stream()
                .filter(r -> studentId.equals(r.getStudentId()))
                .toList();

        List<RegisteredCourseDTO> courses = new ArrayList<>();
        for (Registration registration : studentRegistrations) {
            if (!courseService.existsById(registration.getCourseId())) {
                continue;
            }
            Course course = courseService.getCourseById(registration.getCourseId());
            courses.add(new RegisteredCourseDTO(
                    registration.getId(),
                    registration.getRegistrationDate(),
                    registration.getStatus(),
                    course.getId(),
                    course.getCourseCode(),
                    course.getCourseName(),
                    course.getCredit(),
                    course.getSemester()));
        }

        return new StudentCourseReportDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getPhone(),
                student.getDepartment(),
                courses);
    }
}
