package com.attendance.classroom_attendance.service;

import com.attendance.classroom_attendance.DTO.ClassRequest;
import com.attendance.classroom_attendance.DTO.ClassResponse;
import com.attendance.classroom_attendance.exception.ResourceNotFoundException;
import com.attendance.classroom_attendance.repository.ClassRepository;
import com.attendance.classroom_attendance.entity.Class;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ClassService {
    private final ClassRepository classRepository;
    public ClassService(ClassRepository classRepository) {
        this.classRepository = classRepository;
    }

    // create a class

    public ClassResponse createClass(ClassRequest request)
    {
        String studentName = request.getName().trim();
        String teacherName = request.getTeacher().trim();
        if (classRepository.existsByNameIgnoreCase(studentName)) {
            throw new IllegalArgumentException("Class already exists");
        }
        Class classEntity = new Class();
        classEntity.setName(studentName);
        classEntity.setTeacher(teacherName);

        Class savedClass = classRepository.save(classEntity);
        return convertToResponse(savedClass);
    }


    // read all class

    public List<ClassResponse> getAllClasses()
    {
        return classRepository.findAll().stream().map(this::convertToResponse).toList();
    }


    // read one class
    public ClassResponse getClassById(Long id) {

        Class classEntity = classRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Class not found with id: " + id
                        ));

        return convertToResponse(classEntity);
    }

    //update a class

    public ClassResponse updateClass(long id , ClassRequest request)
    {
        Class classEntity = classRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Class not found with id: " + id));

        String className = request.getName().trim();
        String teacherName = request.getTeacher().trim();

        if (!classEntity.getName().equalsIgnoreCase(className)
                && classRepository.existsByNameIgnoreCase(className)) {

            throw new IllegalArgumentException("Class already exists");
        }

        classEntity.setName(className);
        classEntity.setTeacher(teacherName);

        Class updatedClass = classRepository.save(classEntity);

        return convertToResponse(updatedClass);
    }
    //delete a class
    public void deleteClass(long id)
    {
        Class classEntity = classRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Class not found with id : "+id));
        classRepository.delete(classEntity);
    }

    // entity to dto

    private ClassResponse convertToResponse(Class classEntity)
    {
        ClassResponse response = new ClassResponse();

        response.setId(classEntity.getId());
        response.setName(classEntity.getName());
        response.setTeacher(classEntity.getTeacher());

        return response;
    }
}