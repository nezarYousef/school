package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.Account;
import com.example.projectfx.models.Course;
import com.example.projectfx.models.DataModel;
import com.example.projectfx.models.Lecturer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

import java.io.IOException;

public class AccountController {
    @FXML
    private TextField bookName;
    @FXML
    private TextField courseName;
    @FXML
    private TextField courseId;
    @FXML
    private SplitPane splitPane;
    @FXML
    private TextField password;
    @FXML
    private TextField lectureName;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    /**
     * Adds a new account with the specified lecturer, course, and password to the data model.
     *
     * throws IOException If an I/O exception occurs during the account addition.
     */
    public void addAccountBtn() throws IOException {
        if ((bookName.getText()==null)||(courseName.getText()==null)||(courseId.getText()==null)||(password.getText()==null)||(lectureName.getText()==null)){
            navigation.alert("All Fields must entered ","");
            return;
        }
        if(dataModel.getCourseById(courseId.getText())!=null) {
            dataModel.addAccount(new Account(new Lecturer(lectureName.getText(), new Course(courseId.getText(), courseName.getText(), bookName.getText())), password.getText()));
            navigation.alert("The Lecturer added succesfully", "");
            bookName.clear();
            bookName.clear();
            courseName.clear();
            courseId.clear();
            password.clear();
            lectureName.clear();
        }else {
            navigation.alert("This course is not exist ","");
        }
    }

    /**
     * Navigates back to the manager view.
     */
    public void onBack() {
        navigation.navigateTo(splitPane, navigation.MANAGER_FXML);
    }

    /**
     * Removes the selected account from the data model.
     */
    public void removeAccount() {
        if (dataModel.removeAccountByName(lectureName.getText()) != null) {
            navigation.alert("The Account has been deleted successfully ", "");
        } else {
            navigation.alert("The Account does not exist ", "");
        }
    }

    /**
     * Navigates to the change password view.
     */
    public void changePassword() {
        navigation.navigateTo(splitPane, navigation.CHANGE_PASS);
    }
}
