package com.attendance.classroom_attendance.controller;

import com.attendance.classroom_attendance.DTO.ClassRequest;
import com.attendance.classroom_attendance.DTO.ClassResponse;
import com.attendance.classroom_attendance.service.ClassService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/classes")
public class ClassController {
    private final ClassService classService;

    ClassController(ClassService classService)
    {
        this.classService = classService;
    }
    @PostMapping
    public ResponseEntity<ClassResponse> createClass(@Valid @RequestBody ClassRequest request)
    {
      ClassResponse response = classService.createClass(request);

      return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}