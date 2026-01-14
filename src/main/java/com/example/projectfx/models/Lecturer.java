package com.example.projectfx.models;

import java.util.ArrayList;
public class Lecturer{
    private String LecturerName;
   private ArrayList<Course> courses;
   private Account account;

   public Lecturer(){

   }

    public Account getAccount() {
        return account;
    }

    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public Lecturer(String lecturerName) {
       this.LecturerName = lecturerName;
    }

    public Lecturer(String lecturerName ,Course course){
       courses =new ArrayList<>();
       this.LecturerName =lecturerName;
       courses.add(course);

    }
    public Lecturer(String lecturerName, ArrayList<Course> courses) {
        this.LecturerName = lecturerName;
        this.courses = courses;
    }

    public String getLecturerName() {
        return LecturerName;
    }

    public void setLecturerName(String lecturerName) {
        this.LecturerName = lecturerName;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void addCourses(Course course) {
        courses.add(course);
    }


    @Override
    public String toString() {
        return "Lecturer Name"+", " +LecturerName;
    }
}
