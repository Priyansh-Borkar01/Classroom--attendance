package com.attendance.classroom_attendance.repository;

import com.attendance.classroom_attendance.entity.AttendanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<AttendanceRecord,Long> {
    List<AttendanceRecord> findByClassId(Long classId);

    boolean existsByClassIdAndStudentNameIgnoreCaseAndDate(Long classId, String studentName, LocalDate date);
}