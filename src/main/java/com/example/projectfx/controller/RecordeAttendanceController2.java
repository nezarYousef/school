package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.DataModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

import static com.example.projectfx.controller.RecordeAttendanceController.lectureNameFrom1;

public class RecordeAttendanceController2 {

    @FXML
    private TextField studentId;

    @FXML
    private SplitPane splitPane;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    /**
     * Records the attendance for the student.
     * If the student is registered and has not already registered attendance for the lecture,
     * adds the attendance and clears the student ID text field.
     * If the student is not registered, displays an alert message.
     */
    public void recorde(ActionEvent actionEvent) {
        if (dataModel.getStudentById(studentId.getText()) != null) {
            if (dataModel.isRegisteredInAttendance(studentId.getText(), lectureNameFrom1)) {
                navigation.alert("This Student already registered attendance!",
                        "This Student already registered attendance in this Lecture ;)");
                return;
            }
            dataModel.addAttendance(lectureNameFrom1, studentId.getText());

            studentId.clear();
        } else {
            navigation.alert("This Student is not registered yet!",
                    "This Student is not registered yet!\nTry to register this Student then try again ;)");
        }
    }

    /**
     * Handles the action when the "Back" button is clicked.
     * Navigates to the previous scene.
     * actionEvent The action event triggered by clicking the "Back" button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.RECORDE_ATTENDANCE);
    }

    /**
     * Handles the action when the "Show Attendance" button is clicked.
     * Navigates to the attendance report scene.
     * actionEvent The action event triggered by clicking the "Show Attendance" button.
     */
    public void showAttendanceBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.ATTENDANCE_REPORT);
    }
}
