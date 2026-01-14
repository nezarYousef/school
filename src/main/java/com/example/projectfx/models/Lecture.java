package com.example.projectfx.models;

public class Lecture {
    private String lectureName; // Private variable to store the name of the lecture
    private String classRoom; // Private variable to store the class room of the lecture
    private Course course; // Private variable to store the course associated with the lecture
    private int isPresent; // Private variable to indicate whether the lecture is present (1) or not (0)

    public void setIsPresent(int isPresent) {
        this.isPresent = isPresent; // Sets the value indicating whether the lecture is present
    }

    public int getIsPresent() {
        return isPresent; // Returns the value indicating whether the lecture is present
    }

    public Lecture() {
    }

    public Lecture(String lectureName, String classRoom) {
        this.lectureName = lectureName; // Sets the name of the lecture
        this.classRoom = classRoom; // Sets the class room of the lecture
    }

    public Lecture(String lectureName, String classRoom, Course course) {
        this.lectureName = lectureName; // Sets the name of the lecture
        this.classRoom = classRoom; // Sets the class room of the lecture
        this.course = course; // Sets the course associated with the lecture
    }

    public Course getCourse() {
        return course; // Returns the course associated with the lecture
    }

    public void setCourse(Course course) {
        this.course = course; // Sets the course associated with the lecture
    }

    public String getClassRoom() {
        return classRoom; // Returns the class room of the lecture
    }

    public void setClassRoom(String classRoom) {
        this.classRoom = classRoom; // Sets the class room of the lecture
    }

    public void setPresent(int isPresent) {
        this.isPresent = isPresent; // Sets the value indicating whether the lecture is present
    }

    public int getPresent() {
        return isPresent; // Returns the value indicating whether the lecture is present
    }

    public String getLectureName() {
        return lectureName; // Returns the name of the lecture
    }

    public void setLectureName(String lectureName) {
        this.lectureName = lectureName; // Sets the name of the lecture
    }

    @Override
    public String toString() {
        return lectureName + ", " + classRoom + ", " + course.getCourseId() + ", " + course.getCourseName(); // Returns a string representation of the lecture
    }
}
