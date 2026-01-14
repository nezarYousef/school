package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.DataModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

public class ChangeLecturePassController {

    @FXML
    private SplitPane splitPane;
    @FXML
    private TextField lectureName;
    @FXML
    private TextField newPass;
    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    /**
     * Changes the password for the specified lecture account.
     * Displays an alert message indicating whether the password was changed successfully or not.
     * Clears the input fields after changing the password.
     *
     * actionEvent The event triggered by clicking the change password button.
     */
    public void changePass(ActionEvent actionEvent) {
        if (dataModel.getAccountByName(lectureName.getText()) != null) {
            dataModel.getAccountByName(lectureName.getText()).setPassword(newPass.getText());
            navigation.alert("The password changed successfully", "");
            lectureName.clear();
            newPass.clear();
        } else {
            navigation.alert("This account does not exist!", "Try again and enter correct lecture name");
            lectureName.clear();
        }
    }

    /**
     * Navigates back to the account view.
     *
     *  actionEvent The event triggered by clicking the back button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.ACCOUNT_FXML);
    }
}
