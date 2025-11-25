package com.example.crudrapido.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.crudrapido.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    
}
