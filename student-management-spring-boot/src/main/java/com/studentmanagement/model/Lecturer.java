package com.studentmanagement.model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Lecturer extends Person
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long lecturerId;

    private String departmentID;
    private String assignedCourse;
    private String qualification;

    public Lecturer(String lecturerFirstName, String lecturerLastName, String lecturerEmail, String lecturerPhone, Long lecturerId, String assignedCourse, String qualification)
    {
        super(lecturerFirstName, lecturerLastName, lecturerEmail, lecturerEmail);
        this.lecturerId = lecturerId;
        this.assignedCourse = assignedCourse;
        this.qualification = qualification;
    }

    public Long getLecturerId() {
        return lecturerId;
    }

    public void setLecturerId(Long lecturerId) {
        this.lecturerId = lecturerId;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getAssignedCourse() {
        return assignedCourse;
    }

    public void setAssignedCourse(String assignedCourse) {
        this.assignedCourse = assignedCourse;
    }

    public String getDepartmentID() {
        return departmentID;
    }

    public void setDepartmentID(String departmentID) {
        this.departmentID = departmentID;
    }

    @Override
    public String toString() {
        return "Lecturer{" +
                "LecturerID=" + lecturerId +
                ", LecturerFirstName='" + getFirstName() + '\'' +
                ", LecturerLastName='" + getLastName() + '\'' +
                ", LecturerEmail='" + getEmail() + '\'' +
                ", LecturerPhone='" + getPhone() + '\'' +
                '}';
    }
}
