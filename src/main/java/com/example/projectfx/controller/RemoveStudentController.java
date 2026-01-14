package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.DataModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

public class RemoveStudentController {

    @FXML
    private TextField courseId1;
    @FXML
    private TextField studentId1;
    @FXML
    private SplitPane splitPane;
    @FXML
    private TextField studentId;
    @FXML
    private TextField courseId;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    /**
     * Removes a student from a course.
     * Checks if the student and course exist and removes the student from the course.
     * Displays a success message if the removal is successful.
     * Clears the input fields.
     */
    public void removeStudent(ActionEvent actionEvent) {
        if ((dataModel.getStudentById(studentId.getText()) != null) && (dataModel.getCourseById(courseId.getText()) != null)) {
            navigation.alert("Course removed successfully",
                    "Student: " + dataModel.getStudentById(studentId.getText()).getName()
                            + " removed successfully from Course: " + dataModel.deleteStudentCourseById(courseId.getText(), studentId.getText()).getCourseName());
            clearFields();
        } else {
            navigation.alert("Student ID or Course ID does not exist!", "");
        }
    }

    /**
     * Navigates back to the lecturer view.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LECTURER_FXML);
    }

    /**
     * Adds a course to a student.
     * Checks if the student and course exist and adds the course to the student.
     * Displays a success message if the addition is successful.
     * Clears the input fields.
     */
    public void addCourseToStudent(ActionEvent actionEvent) {
        if ((dataModel.getStudentById(studentId1.getText())!= null) && (dataModel.getCourseById(courseId1.getText()) != null)) {
            dataModel.getStudentById(studentId1.getText()).addCourse(dataModel.getCourseById(courseId1.getText()));
            navigation.alert("Course added successfully",
                    "Course: " + dataModel.getCourseById(courseId1.getText()).getCourseName()
                            + " added successfully to Student: " + dataModel.getStudentById(studentId1.getText()).getName());
            clearFields();
        } else {
            navigation.alert("Student ID or Course ID does not exist!", "");
        }
    }

    /**
     * Clears the input fields.
     */
    private void clearFields() {
        studentId.clear();
        studentId1.clear();
        courseId.clear();
        courseId1.clear();
    }
}
