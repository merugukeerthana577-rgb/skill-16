package com.klu.studentapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.studentapi.model.Student;
import com.klu.studentapi.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    // GET all students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // POST add student
    public Student save(Student student) {
        return repository.save(student);
    }

    // PUT update student
    public Student updateStudent(Long id, Student student) {
        Student existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(student.getName());
            existing.setEmail(student.getEmail());
            existing.setCourse(student.getCourse());
            return repository.save(existing);
        }
        return null;
    }

    // DELETE student
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}