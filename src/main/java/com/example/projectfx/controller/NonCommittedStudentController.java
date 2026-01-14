package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.Course;
import com.example.projectfx.models.DataModel;
import com.example.projectfx.models.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.DirectoryChooser;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class NonCommittedStudentController implements Initializable {
    @FXML
    public TextField percentage;
    @FXML
    SplitPane splitPane;
    @FXML
    public TableView<Student> tableView;
    @FXML
    public TableColumn studentName;
    @FXML
    public TableColumn univID;
    @FXML
    private MenuButton menuCourses;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();
    ArrayList<MenuItem> menuItems = new ArrayList<>();

    private String path;

    /**
     * Sets up the menu items for selecting courses.
     */
    public void setMenuCourses() {
        ArrayList<Course> courses = dataModel.getCourses();
        for (Course course : courses) {
            MenuItem menuItem = new MenuItem(course.getCourseId());
            menuItems.add(menuItem);
            menuCourses.getItems().add(menuItem);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setMenuCourses();
        menuItems();
    }

    /**
     * Sets up the action listeners for the menu items.
     */
    private void menuItems() {
        for (MenuItem item : menuItems) {
            item.setOnAction(actionEvent -> showTable(DataModel.getCourseById(item.getText())));
        }
    }

    /**
     * Handles the action when the "Back" button is clicked.
     * actionEvent The action event triggered by clicking the "Back" button.
     */
    public void onBackBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LECTURER_REPORT);
    }

    /**
     * Displays the table of non-committed students for the selected course.
     *course The selected course.
     */
    public void showTable(Course course) {
        ArrayList<Student> students = dataModel.getNonCommittedStudent(course);
        // Set up the table view
        studentName.setCellValueFactory(new PropertyValueFactory<>("name"));
        univID.setCellValueFactory(new PropertyValueFactory<>("univID"));
        tableView.setItems(FXCollections.observableArrayList(students));

        // Add a listener to the table view selection to display the attendance percentage
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                double attendancePercentage = newSelection.getAttendancePercentage();
                percentage.setText(String.format("%.2f%%", attendancePercentage));
            }
        });

        percentage.clear();
        tableView.refresh();
    }

    @FXML
    public void chooseFile(ActionEvent actionEvent) {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        File selectedDirectory = directoryChooser.showDialog(null);

        if (selectedDirectory != null) {
            String path = selectedDirectory.getAbsolutePath();


            try (PrintWriter printWriter = new PrintWriter(path + "/Non_Committed_Student.csv")) {
                printWriter.println("Gender, Name, ID, Student number,Attendance Percentage");

                ObservableList<Student> data = tableView.getItems();
                if (data != null) {
                    for (Student student : data) {
                        printWriter.println(student.getGender() + ", " + student.getName()
                                + ", " + student.getUnivID() + ", " + student.getPhoneNum() + ", " +
                                student.getAttendancePercentage() + " %");
                    }
                } else {
                    navigation.alert("Please Select the Course First!", "");
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
    }
}
