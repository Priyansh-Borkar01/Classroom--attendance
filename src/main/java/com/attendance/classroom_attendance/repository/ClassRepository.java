package com.attendance.classroom_attendance.repository;

import com.attendance.classroom_attendance.entity.Class;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassRepository extends JpaRepository<Class, Long> {
    boolean existsByNameIgnoreCase(String name);
}