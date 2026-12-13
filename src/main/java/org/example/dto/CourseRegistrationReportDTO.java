package org.example.dto;

import java.time.LocalDate;

public class CourseRegistrationReportDTO {
    private Long registrationId;
    private LocalDate registrationDate;
    private String registrationStatus;
    private Long studentId;
    private String studentName;
    private String studentEmail;
    private Long courseId;
    private String courseCode;
    private String courseName;
    private Integer courseCredit;

    public CourseRegistrationReportDTO() {
    }

    public CourseRegistrationReportDTO(Long registrationId, LocalDate registrationDate, String registrationStatus,
                                       Long studentId, String studentName, String studentEmail,
                                       Long courseId, String courseCode, String courseName, Integer courseCredit) {
        this.registrationId = registrationId;
        this.registrationDate = registrationDate;
        this.registrationStatus = registrationStatus;
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.courseId = courseId;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.courseCredit = courseCredit;
    }

    public Long getRegistrationId() { return registrationId; }
    public void setRegistrationId(Long registrationId) { this.registrationId = registrationId; }

    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }

    public String getRegistrationStatus() { return registrationStatus; }
    public void setRegistrationStatus(String registrationStatus) { this.registrationStatus = registrationStatus; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentEmail() { return studentEmail; }
    public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public Integer getCourseCredit() { return courseCredit; }
    public void setCourseCredit(Integer courseCredit) { this.courseCredit = courseCredit; }
}
