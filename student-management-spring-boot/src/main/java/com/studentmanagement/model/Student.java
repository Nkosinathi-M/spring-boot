package com.studentmanagement.model;


import com.studentmanagement.repository.StudentRepository;
import jakarta.persistence.*;


@Entity     // This class represents an entity that should be persisted in the DB
@Table(name = "student") // ...tells JPA to map your entity to a table named students
public class Student extends Person
{
    @Id // This tells JPA that this represents primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // This tells JPA to use DBs auto-increment mechanism to generate PKs
    private Long studentID;
    private String gender;

    public Student(){
        super();
    }


    public Student(Long studentID, String studentFirstName, String studentLastName, String gender, String studentEmail, String studentPhone)
    {
        super(studentFirstName, studentLastName, studentEmail, studentPhone);
        this.studentID = studentID;
        this.gender = gender;

    }


    public Long getStudentID() {
        return studentID;
    }

    public void setStudentID(Long studentID) {
        this.studentID = studentID;
    }


    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }


    @Override
    public String toString() {
        return "Student{" +
                "studentID=" + studentID +
                ", studentFirstName='" + getFirstName() + '\'' +
                ", studentLastName='" + getLastName() + '\'' +
                ", gender='" + gender + '\'' +
                ", studentEmail='" + getEmail() + '\'' +
                ", studentPhone='" + getPhone() + '\'' +
                '}';
    }
}
