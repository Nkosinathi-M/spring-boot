package com.studentmanagement.service;

import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService
{
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents()
    {
        return studentRepository.findAll();
    }

    // Retrieve by Student ID
    public Optional<Student> getStudentByID(Long studentId){
        return studentRepository.findById(studentId);
    }

    // Retrieve by Student Email
    public Optional<Student> getStudentByEmail(String studentEmail){
        return studentRepository.findByStudentEmail(studentEmail);
    }

    // Save Student
    public Student registerStudent(Student student) {
        return studentRepository.save(student);
    }

    // Delete by Student ID
    public boolean deleteStudent(Long studentID) {
        if (!studentRepository.existsById(studentID))
        {
            return false;
        }
        studentRepository.deleteById(studentID);

        return true;
    }


}
