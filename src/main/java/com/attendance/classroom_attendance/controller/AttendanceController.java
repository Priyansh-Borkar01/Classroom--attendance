package com.attendance.classroom_attendance.controller;

import com.attendance.classroom_attendance.DTO.AttendanceRequest;
import com.attendance.classroom_attendance.DTO.AttendanceResponse;
import com.attendance.classroom_attendance.DTO.AttendanceSummaryResponse;
import com.attendance.classroom_attendance.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    public ResponseEntity<AttendanceResponse> createAttendance(
            @Valid @RequestBody AttendanceRequest request) {

        AttendanceResponse response =
                attendanceService.createAttendance(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    @GetMapping
    public ResponseEntity<List<AttendanceResponse>> getAllAttendance() {

        return ResponseEntity.ok(
                attendanceService.getAllAttendance()
        );
    }

    @GetMapping("/class/{classId}")
    public ResponseEntity<List<AttendanceResponse>> getAttendanceByClass(
            @PathVariable Long classId) {

        return ResponseEntity.ok(
                attendanceService.getAttendanceByClass(classId)
        );
    }

    @GetMapping("/class/{classId}/summary")
    public ResponseEntity<List<AttendanceSummaryResponse>> getAttendanceSummary(
            @PathVariable Long classId) {

        return ResponseEntity.ok(
                attendanceService.getAttendanceSummary(classId)
        );
    }




    @GetMapping("/{id}")
    public ResponseEntity<AttendanceResponse> getAttendanceById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                attendanceService.getAttendanceById(id)
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<AttendanceResponse> updateAttendance(@PathVariable Long id, @Valid @RequestBody AttendanceRequest request)
    {
        AttendanceResponse response =
                attendanceService.updateAttendance(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendance(@PathVariable Long id)
    {
        attendanceService.AttendanceDelete(id);
        return  ResponseEntity.noContent().build();
    }

}
