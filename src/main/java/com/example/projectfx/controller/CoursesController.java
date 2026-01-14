package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.Course;
import com.example.projectfx.models.DataModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

import java.io.IOException;

public class CoursesController {
    @FXML
    private SplitPane splitPane;
    @FXML
    private TextField courseName;
    @FXML
    private TextField bookName;
    @FXML
    private TextField courseId;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    /**
     * Adds a new course to the data model.
     * Checks if the course ID already exists.
     * If the course ID is unique, the course is added to the data model.
     * Displays an alert message indicating whether the course was added successfully or not.
     * Clears the input fields after adding the course.
     * actionEvent The event triggered by clicking the add course button.
     * @throws IOException If an I/O error occurs.
     */
    public void addCourseBtn(ActionEvent actionEvent) throws IOException {
        if ((courseId.getText()==null)||(bookName.getText()==null)||courseId.getText()==null){
            navigation.alert("all fields must entered !","");
            return;
        }
        if (dataModel.getCourseById(courseId.getText()) != null) {
            dataModel.addCourse(new Course(courseName.getText(), bookName.getText(), courseId.getText()));

            navigation.alert("The Course has been added successfully", "Name: " + courseName.getText());
            clearFields();
        } else {
            navigation.alert("This Course already exists!", "Course Name: " +
                    dataModel.getCourseById(courseId.getText()).getCourseName());
        }
    }

    /**
     * Navigates back to the manager view.
     *actionEvent The event triggered by clicking the back button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.MANAGER_FXML);
    }

    /**
     * Deletes a course from the data model.
     * Checks if the course ID exists.
     * If the course ID is found, the course is deleted from the data model.
     * Displays an alert message indicating whether the course was deleted successfully or not.
     * Clears the input fields after deleting the course.
     *actionEvent The event triggered by clicking the delete course button.
     */
    public void deleteCourseBtn(ActionEvent actionEvent) {
        if (dataModel.getCourseById(courseId.getText()) != null) {
            dataModel.deleteDeletedCourseById(courseId.getText());
            navigation.alert("The Course has been deleted successfully", "Name: " +
                    dataModel.deleteCourseById(courseId.getText()).getCourseName());
            clearFields();
        } else {
            navigation.alert("This Course does not exist!", "");
        }
    }

    /**
     * Clears the input fields.
     */
    private void clearFields() {
        courseName.clear();
        courseId.clear();
        bookName.clear();
    }
}
