package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.DataModel;
import com.example.projectfx.models.Student;
import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;

import java.net.URL;
import java.util.ResourceBundle;

public class ShowStudentController implements Initializable {
    @FXML
    private SplitPane splitPane;
    @FXML
    private TableView<Student> tableView;
    @FXML
    private TableColumn gender;
    @FXML
    private TableColumn name;
    @FXML
    private TableColumn univID;
    @FXML
    private TableColumn phoneNum;
    @FXML
    private TableColumn address;
    @FXML
    private TableColumn studentCourses;
    @FXML
    private TextField researchTextFeald;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Set cell value factories for each table column
        gender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        univID.setCellValueFactory(new PropertyValueFactory<>("univID"));
        phoneNum.setCellValueFactory(new PropertyValueFactory<>("phoneNum"));
        address.setCellValueFactory(new PropertyValueFactory<>("address"));
        studentCourses.setCellValueFactory(new PropertyValueFactory<>("studentCourses1"));

        // Populate the table with student data
        tableView.setItems(FXCollections.observableArrayList(dataModel.getStudents()));

        // Create a filtered list and bind it to the search text field
        FilteredList<Student> filteredList = new FilteredList<>(FXCollections.observableArrayList(dataModel.getStudents()), b -> true);
        researchTextFeald.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(Student -> {
                // Filter the list based on the search text field value
                if (newValue.isEmpty() || newValue.isBlank() || newValue == null) {
                    return true;
                }
                String s = newValue.toLowerCase();
                if (Student.getGender().toLowerCase().indexOf(s) > -1) {
                    return true;
                } else if (Student.getName().toLowerCase().indexOf(s) > -1) {
                    return true;
                } else if (Student.getUnivID().toLowerCase().indexOf(s) > -1) {
                    return true;
                } else if (Student.getPhoneNum().toLowerCase().indexOf(s) > -1) {
                    return true;
                } else if (Student.getAddress().toLowerCase().indexOf(s) > -1) {
                    return true;
                } else
                    return false;
            });
        });

        // Create a sorted list and bind it to the table view
        SortedList<Student> sortedList = new SortedList<>(filteredList);
        sortedList.comparatorProperty().bind(tableView.comparatorProperty());
        tableView.setItems(sortedList);

        // Enable editing of the gender, name, univID, phoneNum, and address columns
        gender.setCellFactory(TextFieldTableCell.<Student>forTableColumn());
        gender.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Student, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Student, String> event) {
                final String value = event.getNewValue() != null ? event.getNewValue() : event.getOldValue();
                ((Student) event.getTableView().getItems().get(event.getTablePosition().getRow())).setGender(value);
                tableView.refresh();
            }
        });

        name.setCellFactory(TextFieldTableCell.<Student>forTableColumn());
        name.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Student, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Student, String> event) {
                final String value = event.getNewValue() != null ? event.getNewValue() : event.getOldValue();
                ((Student) event.getTableView().getItems().get(event.getTablePosition().getRow())).setName(value);
                tableView.refresh();
            }
        });

        univID.setCellFactory(TextFieldTableCell.<Student>forTableColumn());
        univID.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Student, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Student, String> event) {
                final String value = event.getNewValue() != null ? event.getNewValue() : event.getOldValue();
                ((Student) event.getTableView().getItems().get(event.getTablePosition().getRow())).setUnivID(value);
                tableView.refresh();
            }
        });

        phoneNum.setCellFactory(TextFieldTableCell.<Student>forTableColumn());
        phoneNum.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Student, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Student, String> event) {
                final String value = event.getNewValue() != null ? event.getNewValue() : event.getOldValue();
                ((Student) event.getTableView().getItems().get(event.getTablePosition().getRow())).setPhoneNum(value);
                tableView.refresh();
            }
        });

        address.setCellFactory(TextFieldTableCell.<Student>forTableColumn());
        address.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Student, String>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Student, String> event) {
                final String value = event.getNewValue() != null ? event.getNewValue() : event.getOldValue();
                ((Student) event.getTableView().getItems().get(event.getTablePosition().getRow())).setAddress(value);
                tableView.refresh();
            }
        });
    }

    /**
     * Handles the back button action.
     * Navigates back to the lecturer report view.
     */
    public void onBackBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.LECTURER_REPORT);
    }
}
