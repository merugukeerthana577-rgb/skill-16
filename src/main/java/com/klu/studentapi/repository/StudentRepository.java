package com.klu.studentapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.studentapi.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}