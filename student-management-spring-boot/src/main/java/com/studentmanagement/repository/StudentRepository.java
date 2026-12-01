package com.studentmanagement.repository;

import com.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long>
{
    // Spring Data JPA generates implementation at runtime
    // We don't implement the repository ourselves, but we extend JpaRepository instead of writing DB methods manually
    // extends JpaRepository     -->    inherits ready-made database operation
    // Student                   -->    entity this repository will manage
    // Long                      -->    data type of the entity's primary key (studentID)

    //void addStudent(Student student);
    //List<Student> findByStudentID(Long studentID);
    Optional<Student> findByStudentEmail(String studentEmail);
    //List<Student> findAll();
    //void deleteByStudentEmail(String studentEmail);
}
