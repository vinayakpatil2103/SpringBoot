package com.example.crudSpringBootApplication.repository;

import com.example.crudSpringBootApplication.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface StudentRepository extends JpaRepository<Student,Long> {

}

