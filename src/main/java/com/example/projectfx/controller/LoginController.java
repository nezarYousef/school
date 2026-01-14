package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.DataModel;
import com.example.projectfx.models.Manager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;

public class LoginController {

    @FXML
    private BorderPane borderPane;
    @FXML
    private PasswordField password;
    @FXML
    private TextField userName;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    /**
     * Handles the action when the login button is clicked.
     *
     * actionEvent The action event triggered by clicking the login button.
     */
    public void loginClick(ActionEvent actionEvent) {
        controlLogIn();
    }

    /**
     * Handles the key pressed event, specifically the ENTER key.
     *
     * keyEvent The key event triggered by pressing a key.
     */
    public void onKeyPressed(KeyEvent keyEvent) {
        if (keyEvent.getCode() == KeyCode.ENTER) {
            controlLogIn();
        }
    }

    /**
     * Controls the login process by validating the entered credentials and navigating to the appropriate view.
     */
    private void controlLogIn() {
        if (dataModel.isAccessibleManager(userName.getText(), password.getText())) {
            navigation.navigateTo(borderPane, navigation.MANAGER_FXML);
        } else if (dataModel.isAccessibleLecturer(userName.getText(), password.getText())) {
            navigation.navigateTo(borderPane, navigation.LECTURER_FXML);
        } else {
            navigation.alert("You are not allowed to access or not registered yet!",
                    "Please try to talk to the manager.");
        }
    }
}
