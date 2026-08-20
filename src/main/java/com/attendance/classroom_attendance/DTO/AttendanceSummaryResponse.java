package com.attendance.classroom_attendance.DTO;

public class AttendanceSummaryResponse {


    private String studentName;
    private long totalClasses;
    private long presentClasses;
    private double attendancePercentage;
    private boolean defaulter;
    public AttendanceSummaryResponse() {
    }
    public AttendanceSummaryResponse(String studentName, long totalClasses, long presentClasses, double attendancePercentage, boolean defaulter) {
        this.studentName = studentName;
        this.totalClasses = totalClasses;
        this.presentClasses = presentClasses;
        this.attendancePercentage = attendancePercentage;
        this.defaulter = defaulter;
    }

    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public long getTotalClasses() {
        return totalClasses;
    }
    public void setTotalClasses(long totalClasses) {
        this.totalClasses = totalClasses;
    }
    public long getPresentClasses() {
        return presentClasses;
    }
    public void setPresentClasses(long presentClasses) {
        this.presentClasses = presentClasses;
    }
    public double getAttendancePercentage() {
        return attendancePercentage;
    }
    public void setAttendancePercentage(double attendancePercentage) {
        this.attendancePercentage = attendancePercentage;
    }
    public boolean isDefaulter() {
        return defaulter;
    }
    public void setDefaulter(boolean defaulter) {
        this.defaulter = defaulter;
    }

}