package com.example.apiexample.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.apiexample.entity.StudentEntity;
import com.example.apiexample.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public void saveStudent(StudentEntity student) {
        repository.save(student);
    }

    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }

    public StudentEntity getStudentById(Long id) {
        Optional<StudentEntity> studentOpt = repository.findById(id);
        return studentOpt.orElse(null);  
    }

    // ✅ NEW METHOD
    public List<StudentEntity> getStudentsByIds(List<Long> ids) {
        return repository.findAllById(ids);
    }
}