package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.DataModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

public class RecordeAttendanceController {

    @FXML
    private SplitPane splitPane;
    @FXML
    private TextField lectureName;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    // Stores the lecture name from the previous scene
    public static String lectureNameFrom1;

    /**
     * Records the attendance for the lecture.
     * If the lecture is registered, initializes the attendance file and navigates to the next scene.
     * If the lecture is not registered, displays an alert message.
     */
    public void recordeAttendance() {
        if (dataModel.getLectureByName(lectureName.getText()) != null) {
            dataModel.initializeAttendanceFile(lectureName.getText());
            final String s = lectureName.getText();
            lectureNameFrom1 = s;
            dataModel.getLectureByName(lectureNameFrom1).getCourse().getCourseId();
            navigation.navigateTo(splitPane, navigation.RECORDE_ATTENDANCE2);
        } else {
            navigation.alert("This Lecture is not registered yet!",
                    "This Lecture is not registered yet!\nTry to register this Lecture then try again ;)");
        }
    }

    /**
     * Handles the action when the "Back" button is clicked.
     * Navigates to the previous scene.
     * actionEvent The action event triggered by clicking the "Back" button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LECTURER_FXML);
    }

    /**
     * Retrieves the lecture name from the previous scene.
     * The lecture name.
     */
    public static String getLectureNameFrom1() {
        return lectureNameFrom1;
    }

    /**
     * Handles the action when the "Import External File" button is clicked.
     * Navigates to the import file scene.
     *actionEvent The action event triggered by clicking the "Import External File" button.
     */
    public void importExternalFile(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.IMPORT_FILE);
    }
}
