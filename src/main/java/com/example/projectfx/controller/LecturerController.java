package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.SplitPane;

public class LecturerController {

    @FXML
    private SplitPane splitPane;
    Navigation navigation = new Navigation();

    /**
     * Navigates to the add student view.
     * actionEvent The event triggered by clicking the add student button.
     */
    public void addStudent(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.ADD_STUDENT_FXML);
    }

    /**
     * Navigates to the remove student view.
     * actionEvent The event triggered by clicking the remove student button.
     */
    public void removeStudent(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.REMOVE_STUDENT_FXML);
    }

    /**
     * Navigates to the add lecture view.
     * actionEvent The event triggered by clicking the add lecture button.
     */
    public void addLecture(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.ADD_LECTURE);
    }

    /**
     * Navigates to the remove lecture view.
     * actionEvent The event triggered by clicking the remove lecture button.
     */
    public void removeLecture(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.REMOVE_LECTURE);
    }

    /**
     * Navigates to the record attendance view.
     * actionEvent The event triggered by clicking the record attendance button.
     */
    public void recordAttendance(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.RECORDE_ATTENDANCE);
    }

    /**
     * Navigates to the lecturer report view.
     * actionEvent The event triggered by clicking the report button.
     */
    public void report(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LECTURER_REPORT);
    }

    /**
     * Navigates back to the login view.
     * actionEvent The event triggered by clicking the back button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LOGIN_FXML);
    }
}
