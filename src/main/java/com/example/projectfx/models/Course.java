package com.example.projectfx.models;

import java.util.ArrayList;

public class Course {
    private String courseName; // Private variable to store the course name
    private Lecturer lecturer; // Private variable to store the lecturer associated with the course
    private String bookName; // Private variable to store the name of the course book
    private String courseId; // Private variable to store the course ID

    private ArrayList<Lecture> lectures; // Private variable to store the list of lectures for the course

    public ArrayList<Lecture> getLectures() {
        return lectures;
    }

    public void setLectures(ArrayList<Lecture> lectures) {
        this.lectures = lectures;
    }

    public void addLecture(Lecture lecture) {
        lectures.add(lecture); // Adds a lecture to the list of lectures for the course
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public Course() {
    }

    public Course(String courseId) {
        this.courseId = courseId;
    }

    public Course(String courseId, String courseName) {
        setCourseId(courseId);
        setCourseName(courseName);
    }

    public Course(String courseName, String courseId, String bookName) {
        this.courseName = courseName;
        this.bookName = bookName;
        this.courseId = courseId;
    }

    public Course(String courseName, Lecturer lecturer, String bookName) {
        this.courseName = courseName;
        this.lecturer = lecturer;
        this.bookName = bookName;
    }

    public String getCourseName() {
        return courseName; // Returns the course name
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName; // Sets the course name
    }

    public Lecturer getLecturer() {
        return lecturer; // Returns the lecturer associated with the course
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer; // Sets the lecturer associated with the course
    }

    public String getBookName() {
        return bookName; // Returns the name of the course book
    }

    public void setBookName(String bookName) {
        this.bookName = bookName; // Sets the name of the course book
    }

    // Modifies the course data using the provided parameters
    public void modifyingCourseData(String courseName, String bookName, Lecturer lecturer) {
        this.setCourseName(courseName);
        this.setBookName(bookName);
        this.setLecturer(lecturer);
    }

    @Override
    public String toString() {
        return getCourseName() + ", " + getCourseId() + ", " + getBookName(); // Returns a string representation of the course
    }
}
