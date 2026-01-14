package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;

public class ShowController {
    @FXML
    private SplitPane splitPane;
    Navigation navigation = new Navigation();

    /**
     * Handles the back button action.
     * Navigates back to the lecturer view.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LECTURER_FXML);
    }

    /**
     * Handles the report student button action.
     * Navigates to the student report view.
     */
    public void reportStudentBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.STUDENT_REPORT);
    }

    /**
     * Handles the report 1 attendance button action.
     * Navigates to the attendance report view.
     */
    public void report1AttendanceBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.ATTENDANCE_REPORT);
    }

    /**
     * Handles the report button action.
     * Navigates to the general report view.
     */
    public void reportBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.REPORT);
    }

    /**
     * Handles the non-committed student button action.
     * Navigates to the non-committed student view.
     */
    public void nonCommittedStudent(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.NON_COMMITTED_STUDENT);
    }

    /**
     * Handles the show lectures button action.
     * Navigates to the show lectures view.
     */
    public void showLectures(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.SHOW_LECTURES);
    }
}
