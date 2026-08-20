package com.attendance.classroom_attendance.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;



public class AttendanceRequest {
    @NotNull
    private Long classId;
    @NotBlank(message = "Student name is required")
    @Size(max = 50, message = "Student name cannot exceed 50 characters")
    private String studentName;
    @NotNull
    private Boolean present;
    @NotNull
    private LocalDate date;
    public Long getClassId() {
        return classId;
    }
    public void setClassId(Long classId) {
        this.classId = classId;
    }
    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setPresent(Boolean present) {
        this.present = present;
    }

    public boolean getPresent() {
        return present;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public LocalDate getDate() {
        return date;
    }
}