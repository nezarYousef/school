package com.example.projectfx.models;

import java.util.ArrayList;

public class Account {
    private Lecturer lecturer; // Private variable to store the lecturer associated with the account
    private String password; // Private variable to store the account password
    private Course course; // Private variable to store the course associated with the account
    private ArrayList<Course> accountCourses; // Private variable to store the list of courses associated with the account

    public ArrayList<Course> getAccountCourses() {
        return accountCourses;
    }

    public void setAccountCourses(ArrayList<Course> accountCourses) {
        this.accountCourses = accountCourses;
    }

    public Account(Lecturer lecturer, String password, ArrayList<Course> accountCourses) {
        this.lecturer = lecturer;
        this.password = password;
        this.accountCourses = accountCourses;
    }

    public Account() {
    }

    public Account(Lecturer lecturer, String password) {
        this.lecturer = lecturer;
        this.password = password;

//        course.setCourseName(courseName);
//        course.setCourseId(courseId);
    }

    public String getCourseName() {
        return course.getCourseName(); // Returns the name of the course associated with the account
    }

    public String getCourseID() {
        return course.getCourseId(); // Returns the ID of the course associated with the account
    }


    public Lecturer getLecturer() {
        return lecturer; // Returns the lecturer associated with the account
    }

    public String getLecturerName() {
        return lecturer.getLecturerName(); // Returns the name of the lecturer associated with the account
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer; // Sets the lecturer associated with the account
    }

    public String getPassword() {
        return password; // Returns the account password
    }

    public void setPassword(String password) {
        this.password = password; // Sets the account password
    }

    public void createAccount(Lecturer lecturer, String password) {
        new Account(lecturer, password); // Creates a new account with the given lecturer and password
    }

    @Override
    public String toString() {
        return lecturer.getLecturerName() + ", " + password + ", " + lecturer.getCourses(); // Returns a string representation of the account
    }
}
