package com.attendance.classroom_attendance.controller;

import com.attendance.classroom_attendance.DTO.ClassRequest;
import com.attendance.classroom_attendance.DTO.ClassResponse;
import com.attendance.classroom_attendance.service.ClassService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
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
    @GetMapping
    public ResponseEntity<List<ClassResponse>> getAllClass()
    {
      List<ClassResponse> response = classService.getAllClasses();

      return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassResponse> getClassById(@PathVariable("id") long classId)
    {
        ClassResponse response = classService.getClassById(classId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClassResponse> updateClass(@PathVariable("id") long classId,@Valid @RequestBody ClassRequest request)
    {
        ClassResponse response = classService.updateClass(classId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClass(@PathVariable("id") long classId)
    {
        classService.deleteClass(classId);
        return ResponseEntity.noContent().build();
    }

}