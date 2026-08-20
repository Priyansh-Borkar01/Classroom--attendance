package com.attendance.classroom_attendance.DTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClassRequest  {
    @NotBlank(message = "Class name is required")
    @Size(max = 50, message = "Class name cannot exceed 50 characters")
    private String name;

    @NotBlank(message = "Teacher name is required")
    @Size(max = 50, message = "Teacher name cannot exceed 50 characters")
    private String teacher;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getTeacher() {
        return teacher;
    }
    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }
}
