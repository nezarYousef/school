package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.DataModel;
import com.example.projectfx.models.Lecture;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

public class AddLectureController {
    @FXML
    private TextField lectureName;
    @FXML
    private TextField classRoom;
    @FXML
    private TextField courseId;
    @FXML
    private SplitPane splitPane;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    /**
     * Adds a new lecture with the specified details to the data model.
     * Displays an alert message indicating whether the lecture was added successfully or not.
     * Clears the input fields after adding the lecture.
     *  actionEvent The event triggered by clicking the add lecture button.
     */
    public void addLectureBtn(ActionEvent actionEvent) {
        if (dataModel.getCourseById(courseId.getText()) != null) {
            dataModel.addLecture(new Lecture(lectureName.getText(), classRoom.getText(), dataModel.getCourseById(courseId.getText())));
            navigation.alert("The Lecture has been added successfully ", "The Lecture has been added successfully " +
                    dataModel.getCourseById(courseId.getText()).getCourseName());
            lectureName.clear();
            classRoom.clear();
            courseId.clear();
        } else {
            navigation.alert("This Course does not exist!", "!!");
        }
    }

    /**
     * Navigates back to the lecturer view.
     *  actionEvent The event triggered by clicking the back button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LECTURER_FXML);
    }
}
