package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.Course;
import com.example.projectfx.models.DataModel;
import com.example.projectfx.models.Lecture;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class ShowLecturesController implements Initializable {

    @FXML
    private SplitPane splitPane;
    @FXML
    private TableView<Lecture> tableView;
    @FXML
    private TableColumn<Lecture, String> lectureName; // Added generic type parameter
    @FXML
    private TableColumn<Lecture, String> classRoom; // Added generic type parameter
    @FXML
    private MenuButton menuCourses;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();
    private ArrayList<MenuItem> menuItems = new ArrayList<>();

    /**
     * Sets up the menu items in the menuCourses menu button based on the available courses.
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
        for (MenuItem item : menuItems) {
            item.setOnAction(actionEvent -> showTable(DataModel.getCourseById(item.getText())));
        }
    }

    /**
     * Handles the back button action.
     * Navigates back to the lecturer report view.
     */
    public void onBackBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LECTURER_REPORT);
    }

    /**
     * Displays the lectures table for the selected course.
     *
     * course The selected course.
     */
    public void showTable(Course course) {
        lectureName.setCellValueFactory(new PropertyValueFactory<>("lectureName"));
        classRoom.setCellValueFactory(new PropertyValueFactory<>("classRoom"));
        tableView.setItems(FXCollections.observableArrayList(course.getLectures()));
    }
}
