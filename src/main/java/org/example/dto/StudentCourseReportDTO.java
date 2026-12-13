package org.example.dto;

import java.util.ArrayList;
import java.util.List;

public class StudentCourseReportDTO {
    private Long studentId;
    private String studentName;
    private String studentEmail;
    private String studentPhone;
    private String department;
    private int totalCourses;
    private int totalCredits;
    private List<RegisteredCourseDTO> courses = new ArrayList<>();

    public StudentCourseReportDTO() {
    }

    public StudentCourseReportDTO(Long studentId, String studentName, String studentEmail,
                                  String studentPhone, String department, List<RegisteredCourseDTO> courses) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.studentPhone = studentPhone;
        this.department = department;
        setCourses(courses);
    }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentEmail() { return studentEmail; }
    public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }

    public String getStudentPhone() { return studentPhone; }
    public void setStudentPhone(String studentPhone) { this.studentPhone = studentPhone; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getTotalCourses() { return totalCourses; }
    public void setTotalCourses(int totalCourses) { this.totalCourses = totalCourses; }

    public int getTotalCredits() { return totalCredits; }
    public void setTotalCredits(int totalCredits) { this.totalCredits = totalCredits; }

    public List<RegisteredCourseDTO> getCourses() { return courses; }

    public void setCourses(List<RegisteredCourseDTO> courses) {
        this.courses = courses == null ? new ArrayList<>() : courses;
        this.totalCourses = this.courses.size();
        this.totalCredits = this.courses.stream()
                .mapToInt(c -> c.getCredit() == null ? 0 : c.getCredit())
                .sum();
    }
}
