package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.DataModel;
import com.example.projectfx.models.Manager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class ChangeManagerPassController {

    @FXML
    private TextField oldName;
    @FXML
    private TextField newName;
    @FXML
    private SplitPane splitPane;
    @FXML
    private TextField oldPass;
    @FXML
    private TextField newPass;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();
    ArrayList<Manager> managerList = dataModel.getManager();

    /**
     * Navigates back to the manager view.
     *actionEvent The event triggered by clicking the back button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.MANAGER_FXML);
    }

    /**
     * Changes the username and password for the manager.
     * Compares the old username and password with the existing manager credentials.
     * If a match is found, the username and password are updated with the new values.
     *actionEvent The event triggered by clicking the change password button.
     */
    public void changePass(ActionEvent actionEvent) {
        String newUserName = newName.getText();
        String newPassword = newPass.getText();
        String oldUserName = oldName.getText();
        String oldPassword = oldPass.getText();

        for (Manager manager : managerList) {
            if (manager.getPassword().equals(oldPassword) && manager.getName().equals(oldUserName)) {
                manager.setPassword(newPassword);
                manager.setName(newUserName);
                navigation.alert("Password and name change Succesfully !","");
                break;
            }
        }
    }
}
