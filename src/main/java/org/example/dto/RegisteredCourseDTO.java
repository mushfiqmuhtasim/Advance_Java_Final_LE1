package org.example.dto;

import java.time.LocalDate;

public class RegisteredCourseDTO {
    private Long registrationId;
    private LocalDate registrationDate;
    private String registrationStatus;
    private Long courseId;
    private String courseCode;
    private String courseName;
    private Integer credit;
    private String semester;

    public RegisteredCourseDTO() {
    }

    public RegisteredCourseDTO(Long registrationId, LocalDate registrationDate, String registrationStatus,
                               Long courseId, String courseCode, String courseName,
                               Integer credit, String semester) {
        this.registrationId = registrationId;
        this.registrationDate = registrationDate;
        this.registrationStatus = registrationStatus;
        this.courseId = courseId;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credit = credit;
        this.semester = semester;
    }

    public Long getRegistrationId() { return registrationId; }
    public void setRegistrationId(Long registrationId) { this.registrationId = registrationId; }

    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }

    public String getRegistrationStatus() { return registrationStatus; }
    public void setRegistrationStatus(String registrationStatus) { this.registrationStatus = registrationStatus; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public Integer getCredit() { return credit; }
    public void setCredit(Integer credit) { this.credit = credit; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
}
