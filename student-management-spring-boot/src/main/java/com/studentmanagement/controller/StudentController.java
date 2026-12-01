package com.studentmanagement.controller;
import com.studentmanagement.model.Student;

import com.studentmanagement.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/students")
public class StudentController
{
    private StudentService studentService;

    public  StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(
            @RequestBody Student student)
    {
        Student savedStudent = studentService.registerStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }

    @GetMapping("/{studentID}")
    public ResponseEntity<Student> findByStudentID(@PathVariable Long studentID)
    {
        return studentService.getStudentByID(studentID)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{studentEmail}")
    public Optional<Student> findByStudentEmail(@PathVariable String studentEmail)
    {
        return studentService.getStudentByEmail(studentEmail);
    }

    @GetMapping("/findAll")
    public  List<Student> findAll()
    {
        return studentService.getAllStudents();
    }

    @DeleteMapping("/{studentID}")
    public ResponseEntity<Void> deleteByStudentID(@PathVariable Long studentID)
    {

        boolean deleted = studentService.deleteStudent(studentID);

        if(!deleted)
        {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
    /**

    public Student getStudentById(Long studentId)
    {
        return studentService.getStudent(studentId);
    }*/
}
