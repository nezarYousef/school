package com.example.projectfx;


import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;

import java.io.IOException;
import java.util.Objects;

public class Navigation {
    public final String LOGIN_FXML = "views/login-view.fxml";
    public final String LECTURER_FXML = "views/lecturer-view.fxml";
    public final String MANAGER_FXML = "views/manager-view.fxml";
    public final String ACCOUNT_FXML = "views/CreateAccount-view.fxml";
    public final String COURSE_FXML = "views/courses.fxml";
    public final String ADD_STUDENT_FXML = "views/addStudent.fxml";
    public final String REMOVE_STUDENT_FXML = "views/removeStudent.fxml";
    public final String ADD_LECTURE = "views/addLecture.fxml";
    public final String REMOVE_LECTURE = "views/removeLecture.fxml";
    public final String RECORDE_ATTENDANCE = "views/recordAttendance.fxml";
    public final String CHANGE_PASS= "views/changeLecturerPassword.fxml";
    public final String REPORT_COURSES = "views/showCourse.fxml";
    public final String REPORT_ACCOUNTS = "views/showAccounts.fxml";

    public final String RECORDE_ATTENDANCE2= "views/recordAttendance2.fxml";
    public final String MANAGER_SHOW = "views/managerShows-view.fxml";
    public final String LECTURER_REPORT= "views/lecturerShows-view.fxml";
    public final String STUDENT_REPORT= "views/showStudent.fxml";
    public final String ATTENDANCE_REPORT= "views/showAttendance.fxml";
    public final String REPORT= "views/report.fxml";

    public  final String IMPORT_FILE = "views/importFile.fxml";

    public  final String NON_COMMITTED_STUDENT = "views/nonCommittedStudent.fxml";
    public  final String SHOW_LECTURES = "views/showLectures.fxml";

    public  final String CHANG_MANAGER_PASS = "views/changeManagerPass.fxml";






    public void navigateTo(Parent rootPane, String path) {
        try {
            // Load the FXML file based on the provided path
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(path)));
            // Set the loaded FXML file as the root of the scene in the given rootPane
            rootPane.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void alert(String massage,String name){
        // Create a new information alert
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        // Set the header text of the alert
        alert.setHeaderText(massage);
        // Set the title of the alert
        alert.setTitle("Done");
        // Set the content text of the alert
        alert.setContentText(name);
        // Display the alert and wait for the user to close it
        alert.showAndWait();
    }
}