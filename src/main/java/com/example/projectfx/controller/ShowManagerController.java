package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;

public class ShowManagerController {
    @FXML
    private SplitPane splitPane;

    Navigation navigation = new Navigation();

    /**
     * Handles the back button action.
     * Navigates back to the manager view.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.MANAGER_FXML);
    }

    /**
     * Handles the report courses button action.
     * Navigates to the report courses view.
     */
    public void reportCoursesBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.REPORT_COURSES);
    }

    /**
     * Handles the report accounts button action.
     * Navigates to the report accounts view.
     */
    public void reportAcountsBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.REPORT_ACCOUNTS);
    }
}
