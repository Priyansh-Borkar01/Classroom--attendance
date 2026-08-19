package com.attendance.classroom_attendance.DTO;
import jakarta.validation.constraints.NotBlank;
public class ClassRequest  {
    @NotBlank
    private String name;
    @NotBlank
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
