package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.Course;
import com.example.projectfx.models.DataModel;
import com.example.projectfx.models.Student;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;

public class AddStudentController {
    @FXML
    private SplitPane splitPane;
    @FXML
    private TextField studentId;
    @FXML
    private TextField phoneNum;
    @FXML
    private TextField address;
    @FXML
    private TextField studentName;
    @FXML
    private TextField gender;

    DataModel dataModel = new DataModel();
    Navigation navigation = new Navigation();
    Course course;

    /**
     * Adds a new student with the specified details to the data model.
     * Displays an alert message indicating whether the student was added successfully or not.
     * Clears the input fields after adding the student.
     *actionEvent The event triggered by clicking the add student button.
     */
    public void addStudentBtn(ActionEvent actionEvent) {
        if ((!studentId.getText().isEmpty()) && (!studentName.getText().isEmpty()) &&
                (!phoneNum.getText().isEmpty()) && (!address.getText().isEmpty()) && (!gender.getText().isEmpty())) {
            if (dataModel.getStudentById(studentId.getText()) == null) {
                if (!(gender.getText().equals("M")) || !(gender.getText().equals("F"))) {
                    navigation.alert("Please Enter M : for male ...or F :for female", "");
                    return;
                }
                dataModel.addStudent(new Student(gender.getText(), studentName.getText(), studentId.getText(),
                        phoneNum.getText(), address.getText()));

                navigation.alert("The Student has been added successfully", "Name: " + studentName.getText());
                clearFields();
            } else {
                navigation.alert("This Student already exists!", "Name: " +
                        dataModel.getStudentById(studentId.getText()));
            }
        } else {
            navigation.alert("All Data must be Entered!", "Make sure you have entered all fields");
        }
    }

    /**
     * Clears the input fields.
     */
    private void clearFields() {
        studentId.clear();
        studentName.clear();
        phoneNum.clear();
        address.clear();
        gender.clear();
    }

    /**
     * Navigates back to the lecturer view.
     *actionEvent The event triggered by clicking the back button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LECTURER_FXML);
    }
}
