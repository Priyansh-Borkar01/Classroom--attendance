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
        Class classEntity = new Class();
        classEntity.setName(request.getName());
        classEntity.setTeacher(request.getTeacher());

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
                                "Class not found with id: " + id
                        ));
        classEntity.setName(request.getName());
        classEntity.setTeacher(request.getTeacher());
        Class updateClass = classRepository.save(classEntity);
        return convertToResponse(updateClass);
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