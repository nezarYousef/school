package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.DataModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

public class RemoveLectureController {

    @FXML
    private SplitPane splitPane;
    @FXML
    private TextField lectureName;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    /**
     * Handles the action when the "Back" button is clicked.
     * Navigates to the previous scene.
     * actionEvent The action event triggered by clicking the "Back" button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LECTURER_FXML);
    }

    /**
     * Handles the action when the "Remove Lecture" button is clicked.
     * If the lecture exists, deletes the lecture from the system and displays a success message.
     * If the lecture does not exist, displays an alert message.
     * actionEvent The action event triggered by clicking the "Remove Lecture" button.
     */
    public void removeLectureBtn(ActionEvent actionEvent) {
        if (dataModel.getLectureByName(lectureName.getText()) != null) {
            dataModel.deleteLectureByName(lectureName.getText());
            navigation.alert("This Lecture has been deleted successfully", lectureName.getText());
            lectureName.getText();
        } else {
            navigation.alert("This Lecture does not exist", "!!");
        }
    }

}
