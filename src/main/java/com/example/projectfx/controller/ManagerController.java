package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.SplitPane;

public class ManagerController {

    @FXML
    private SplitPane splitPane;
    @FXML
    private Button createAccount;
    @FXML
    private Button course;

    Navigation navigation = new Navigation();

    /**
     * Handles the action when the "Create Account" button is clicked.
     *
     * actionEvent The action event triggered by clicking the "Create Account" button.
     */
    public void createAccountClik(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.ACCOUNT_FXML);
    }

    /**
     * Handles the action when the "Course" button is clicked.
     *
     * actionEvent The action event triggered by clicking the "Course" button.
     */
    public void courseClik(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.COURSE_FXML);
    }

    /**
     * Handles the action when the "Back" button is clicked.
     *
     * actionEvent The action event triggered by clicking the "Back" button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LOGIN_FXML);
    }

    /**
     * Handles the action when the "Report" button is clicked.
     *
     * actionEvent The action event triggered by clicking the "Report" button.
     */
    public void reportBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.MANAGER_SHOW);
    }

    /**
     * Handles the action when the "Change My Password" button is clicked.
     *
     * actionEvent The action event triggered by clicking the "Change My Password" button.
     */
    public void onChangeMyPass(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.CHANG_MANAGER_PASS);
    }
}
