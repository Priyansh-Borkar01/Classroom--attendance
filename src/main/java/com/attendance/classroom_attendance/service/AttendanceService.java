package com.attendance.classroom_attendance.service;

import com.attendance.classroom_attendance.DTO.AttendanceRequest;
import com.attendance.classroom_attendance.DTO.AttendanceResponse;
import com.attendance.classroom_attendance.DTO.AttendanceSummaryResponse;
import com.attendance.classroom_attendance.entity.AttendanceRecord;
import com.attendance.classroom_attendance.repository.AttendanceRepository;
import com.attendance.classroom_attendance.repository.ClassRepository;
import com.attendance.classroom_attendance.entity.Class;
import com.attendance.classroom_attendance.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AttendanceService{
    private final ClassRepository classRepository;
    private final AttendanceRepository attendanceRepository;
    public AttendanceService(AttendanceRepository attendanceRepository, ClassRepository classRepository) {
        this.attendanceRepository = attendanceRepository;
        this.classRepository = classRepository;
    }

    // create Attendance
    public AttendanceResponse createAttendance(AttendanceRequest request) {
        Class classEntity = classRepository.findById(request.getClassId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Class not found with id: " + request.getClassId()));

        String studentName = request.getStudentName().trim();

        if (request.getDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Attendance date cannot be in the future");
        }

        if (attendanceRepository.existsByClassIdAndStudentNameIgnoreCaseAndDate(
                request.getClassId(),
                studentName,
                request.getDate())) {

            throw new IllegalArgumentException(
                    "Attendance already exists for this student on this date");
        }

        AttendanceRecord attendance = new AttendanceRecord();

        attendance.setClassId(classEntity.getId());
        attendance.setStudentName(studentName);
        attendance.setPresent(request.getPresent());
        attendance.setDate(request.getDate());

        AttendanceRecord savedAttendance = attendanceRepository.save(attendance);

        return convertToResponse(savedAttendance);
    }

    // get all attendance
    public List<AttendanceResponse> getAllAttendance() {
        return attendanceRepository.findAll().stream().map(this::convertToResponse).toList();
    }
    // get attendance by id
    public AttendanceResponse getAttendanceById(Long id) {
        AttendanceRecord attendance = attendanceRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Attendance not found with id: " + id));
        return convertToResponse(attendance);
    }
    // get attendance by class
    public List<AttendanceResponse> getAttendanceByClass(Long classId) {

        return attendanceRepository.findByClassId(classId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    // update attendance
    public AttendanceResponse updateAttendance(Long id, AttendanceRequest request) {

        AttendanceRecord attendance = attendanceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Attendance not found with id: " + id));

        classRepository.findById(request.getClassId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Class not found with id: " + request.getClassId()));

        String studentName = request.getStudentName().trim();

        if (request.getDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Attendance date cannot be in the future");
        }

        boolean duplicate =
                attendanceRepository.existsByClassIdAndStudentNameIgnoreCaseAndDate(
                        request.getClassId(),
                        studentName,
                        request.getDate());

        boolean sameRecord =
                attendance.getClassId().equals(request.getClassId()) &&
                        attendance.getStudentName().equalsIgnoreCase(studentName) &&
                        attendance.getDate().equals(request.getDate());

        if (duplicate && !sameRecord) {
            throw new IllegalArgumentException(
                    "Attendance already exists for this student on this date");
        }

        attendance.setClassId(request.getClassId());
        attendance.setStudentName(studentName);
        attendance.setPresent(request.getPresent());
        attendance.setDate(request.getDate());

        AttendanceRecord updatedAttendance = attendanceRepository.save(attendance);

        return convertToResponse(updatedAttendance);
    }
   // delete attendance

    public void AttendanceDelete(Long id) {
        AttendanceRecord attendance =
                attendanceRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Attendance not found with id: " + id
                                ));

        attendanceRepository.delete(attendance);
    }


    // attendanceSummary
    public List<AttendanceSummaryResponse> getAttendanceSummary(Long classId) {

        List<AttendanceRecord> records =
                attendanceRepository.findByClassId(classId);

        Map<String, List<AttendanceRecord>> studentRecords =
                records.stream()
                        .collect(Collectors.groupingBy(
                                AttendanceRecord::getStudentName
                        ));

        return studentRecords.entrySet()
                .stream()
                .map(entry -> {

                    String studentName = entry.getKey();
                    List<AttendanceRecord> studentAttendance = entry.getValue();

                    long totalClasses = studentAttendance.size();

                    long presentClasses = studentAttendance.stream()
                            .filter(record -> record.getPresent())
                            .count();

                    double attendancePercentage =
                            totalClasses == 0
                                    ? 0
                                    : Math.round(((presentClasses * 100.0) / totalClasses) * 100.0) / 100.0;

                    boolean defaulter = attendancePercentage < 75;

                    return new AttendanceSummaryResponse(
                            studentName,
                            totalClasses,
                            presentClasses,
                            attendancePercentage,
                            defaulter
                    );
                })
                .toList();
    }
    //DTO
    private AttendanceResponse convertToResponse(AttendanceRecord attendance) {

        AttendanceResponse response = new AttendanceResponse();

        response.setId(attendance.getId());
        response.setClassId(attendance.getClassId());
        response.setStudentName(attendance.getStudentName());
        response.setPresent(attendance.getPresent());
        response.setDate(attendance.getDate());

        return response;
    }
}