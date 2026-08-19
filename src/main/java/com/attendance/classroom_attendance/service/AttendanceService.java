package com.attendance.classroom_attendance.service;

import com.attendance.classroom_attendance.DTO.AttendanceRequest;
import com.attendance.classroom_attendance.DTO.AttendanceResponse;
import com.attendance.classroom_attendance.entity.AttendanceRecord;
import com.attendance.classroom_attendance.repository.AttendanceRepository;
import com.attendance.classroom_attendance.repository.ClassRepository;
import com.attendance.classroom_attendance.entity.Class;
import com.attendance.classroom_attendance.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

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

        if(attendanceRepository.existsByClassIdAndStudentNameAndDate(request.getClassId(), request.getStudentName(), request.getDate())){
            throw new IllegalArgumentException(
                    "Attendance already exists for this student on this date"
            );
        }
        classRepository.findById(request.getClassId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Class not found with id: " + request.getClassId()
                        ));
        AttendanceRecord attendance = new AttendanceRecord();

        attendance.setClassId(request.getClassId());
        attendance.setStudentName(request.getStudentName());
        attendance.setPresent(request.getPresent());
        attendance.setDate(request.getDate());

        AttendanceRecord savedAttendance =
                attendanceRepository.save(attendance);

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
                        new ResourceNotFoundException("Attendance not found with id: " + id));

        attendance.setClassId(request.getClassId());
        attendance.setStudentName(request.getStudentName());
        attendance.setPresent(request.getPresent());
        attendance.setDate(request.getDate());

        AttendanceRecord updatedAttendance =
                attendanceRepository.save(attendance);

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