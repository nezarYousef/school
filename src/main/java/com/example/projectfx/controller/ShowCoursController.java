package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.Course;
import com.example.projectfx.models.DataModel;
import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;

import java.net.URL;
import java.util.ResourceBundle;

public class ShowCoursController implements Initializable {
    @FXML
    private SplitPane splitPane;
    @FXML
    private TableColumn<Course, String> coursesName; // Added generic type parameter
    @FXML
    private TableColumn<Course, String> coursesID; // Added generic type parameter
    @FXML
    private TableColumn<Course, String> bookName; // Added generic type parameter
    @FXML
    private TableView<Course> tableView;
    /////////////////////////////////
    @FXML
    private TextField researchTextField;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        coursesName.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        coursesID.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        bookName.setCellValueFactory(new PropertyValueFactory<>("bookName"));
        tableView.setItems(FXCollections.observableArrayList(dataModel.getCourses()));

        FilteredList<Course> filteredList = new FilteredList<>(FXCollections.observableArrayList(dataModel.getCourses()), b -> true);
        researchTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(course -> {
                if (newValue == null || newValue.isEmpty() || newValue.isBlank()) {
                    return true;
                }
                String s = newValue.toLowerCase();
                if (course.getCourseName().toLowerCase().contains(s)) {
                    return true;
                } else if (course.getCourseId().toLowerCase().contains(s)) {
                    return true;
                } else if (course.getBookName().toLowerCase().contains(s)) {
                    return true;
                } else {
                    return false;
                }
            });
        });

        SortedList<Course> sortedList = new SortedList<>(filteredList);
        sortedList.comparatorProperty().bind(tableView.comparatorProperty());

        coursesName.setCellFactory(TextFieldTableCell.<Course>forTableColumn());
        coursesName.setOnEditCommit(new EventHandler<CellEditEvent<Course, String>>() {
            @Override
            public void handle(CellEditEvent<Course, String> event) {
                final String value = event.getNewValue() != null ? event.getNewValue() : event.getOldValue();
                ((Course) event.getTableView().getItems().get(event.getTablePosition().getRow())).setCourseName(value);
                tableView.refresh();
            }
        });

        coursesID.setCellFactory(TextFieldTableCell.<Course>forTableColumn());
        coursesID.setOnEditCommit(new EventHandler<CellEditEvent<Course, String>>() {
            @Override
            public void handle(CellEditEvent<Course, String> event) {
                final String value = event.getNewValue() != null ? event.getNewValue() : event.getOldValue();
                ((Course) event.getTableView().getItems().get(event.getTablePosition().getRow())).setCourseId(value);
                tableView.refresh();
            }
        });

        bookName.setCellFactory(TextFieldTableCell.<Course>forTableColumn());
        bookName.setOnEditCommit(new EventHandler<CellEditEvent<Course, String>>() {
            @Override
            public void handle(CellEditEvent<Course, String> event) {
                final String value = event.getNewValue() != null ? event.getNewValue() : event.getOldValue();
                ((Course) event.getTableView().getItems().get(event.getTablePosition().getRow())).setBookName(value);
                tableView.refresh();
            }
        });

        tableView.setItems(sortedList);
    }

    /**
     * Handles the back button action.
     * Navigates back to the manager show view.
     */
    public void onBackBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.MANAGER_SHOW);
    }
}
