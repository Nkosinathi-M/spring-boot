package com.studentmanagement.model;


import com.studentmanagement.repository.StudentRepository;
import jakarta.persistence.*;


@Entity     // This class represents an entity that should be persisted in the DB
@Table(name = "student") // ...tells JPA to map your entity to a table named students
public class Student
{
    @Id // This tells JPA that this represents primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // This tells JPA to use DBs auto-increment mechanism to generate PKs
    private Long studentID;

    private String studentFirstName;
    private String studentLastName;
    private String gender;
    private String studentEmail;
    private String studentPhone;

    public Student(){}


    public Student(Long studentID, String studentFirstName, String studentLastName, String gender, String studentEmail, String studentPhone)
    {
        this.studentID = studentID;
        this.studentFirstName = studentFirstName;
        this.studentLastName = studentLastName;
        this.gender = gender;
        this.studentEmail = studentEmail;
        this.studentPhone = studentPhone;
    }

    public Student(String studentFirstName,
                   String studentLastName,
                   String gender,
                   String studentEmail,
                   String studentPhone) {

        this.studentFirstName = studentFirstName;
        this.studentLastName = studentLastName;
        this.gender = gender;
        this.studentEmail = studentEmail;
        this.studentPhone = studentPhone;
    }

    public Long getStudentID() {
        return studentID;
    }

    public void setStudentID(Long studentID) {
        this.studentID = studentID;
    }

    public String getStudentPhone() {
        return studentPhone;
    }

    public void setStudentPhone(String studentPhone) {
        this.studentPhone = studentPhone;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getStudentLastName() {
        return studentLastName;
    }

    public void setStudentLastName(String studentLastName) {
        this.studentLastName = studentLastName;
    }

    public String getStudentFirstName() {
        return studentFirstName;
    }

    public void setStudentFirstName(String studentFirstName) {
        this.studentFirstName = studentFirstName;
    }


    @Override
    public String toString() {
        return "Student{" +
                "studentID=" + studentID +
                ", studentFirstName='" + studentFirstName + '\'' +
                ", studentLastName='" + studentLastName + '\'' +
                ", gender='" + gender + '\'' +
                ", studentEmail='" + studentEmail + '\'' +
                ", studentPhone='" + studentPhone + '\'' +
                '}';
    }
}
