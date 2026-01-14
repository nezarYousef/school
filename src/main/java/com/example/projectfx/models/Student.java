package com.example.projectfx.models;

import java.util.ArrayList;

public class Student {
    private String gender; // Private variable to store the gender of the student
    private String name; // Private variable to store the name of the student
    private String univID; // Private variable to store the university ID of the student
    private String phoneNum; // Private variable to store the phone number of the student
    private String address; // Private variable to store the address of the student
    private ArrayList<Course> studentCourses1; // Private variable to store the courses of the student
    private double attendancePercentage; // Private variable to store the attendance percentage of the student

    public double getAttendancePercentage() {
        return attendancePercentage; // Returns the attendance percentage of the student
    }

    public void setAttendancePercentage(double attendancePercentage) {
        this.attendancePercentage = attendancePercentage; // Sets the attendance percentage of the student
    }

    public Student() {
    }

    public Student(String gender, String name, String univID) {
        this.gender = gender; // Sets the gender of the student
        this.name = name; // Sets the name of the student
        this.univID = univID; // Sets the university ID of the student
    }

    public Student(String gender, String name, String univID, String phoneNum, String address, ArrayList<Course> courses) {
        this.gender = gender; // Sets the gender of the student
        this.name = name; // Sets the name of the student
        this.univID = univID; // Sets the university ID of the student
        this.phoneNum = phoneNum; // Sets the phone number of the student
        this.address = address; // Sets the address of the student
        this.studentCourses1 = courses; // Sets the courses of the student
    }

    public Student(String gender, String name, String univID, String phoneNum, String address) {
        this.gender = gender; // Sets the gender of the student
        this.name = name; // Sets the name of the student
        this.univID = univID; // Sets the university ID of the student
        this.phoneNum = phoneNum; // Sets the phone number of the student
        this.address = address; // Sets the address of the student
    }

    public String getName() {
        return name; // Returns the name of the student
    }

    public void setName(String name) {
        this.name = name; // Sets the name of the student
    }

    public String getUnivID() {
        return univID; // Returns the university ID of the student
    }

    public void setUnivID(String univID) {
        this.univID = univID; // Sets the university ID of the student
    }

    public String getPhoneNum() {
        return phoneNum; // Returns the phone number of the student
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum; // Sets the phone number of the student
    }

    public String getAddress() {
        return address; // Returns the address of the student
    }

    public void setAddress(String address) {
        this.address = address; // Sets the address of the student
    }

    public String getGender() {
        return gender; // Returns the gender of the student
    }

    public void setGender(String gender) {
        this.gender = gender; // Sets the gender of the student
    }

    public ArrayList<Course> getStudentCourses1() {
        return studentCourses1; // Returns the courses of the student
    }

    public void setStudentCourses1(ArrayList<Course> studentCourses1) {
        this.studentCourses1 = studentCourses1; // Sets the courses of the student
    }

    public void addCourse(Course course) {
        this.studentCourses1.add(course); // Adds a course to the student's course list
    }

    @Override
    public String toString() {
        return gender + ", " + name + ", " + univID + ", " + phoneNum + ", " + address + ", " + studentCourses1; // Returns a string representation of the student
    }
}
