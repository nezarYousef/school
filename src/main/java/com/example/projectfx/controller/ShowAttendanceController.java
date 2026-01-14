package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.Course;
import com.example.projectfx.models.DataModel;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.TextFieldTableCell;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import static com.example.projectfx.controller.RecordeAttendanceController.lectureNameFrom1;

public class ShowAttendanceController implements Initializable {

    @FXML
    private SplitPane splitPane;
    @FXML
    private TableColumn<ObservableList<String>, String> studentName;
    @FXML
    private TableColumn<ObservableList<String>, String> studentIsPresent;
    @FXML
    private TableColumn<ObservableList<String>, String> univID;
    @FXML
    private TextField numberOfStudent;
    @FXML
    private TextField percentage;
    @FXML
    private TextField searchTextField;
    @FXML
    private TextField lectureName;
    @FXML
    private TextField classRoom;
    @FXML
    private TextField courseName;
    @FXML
    private TableView<ObservableList<String>> tableView;

    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    private ArrayList<String> data;

    /**
     * Navigates back to the record attendance view.
     */
    public void onBackBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.RECORDE_ATTENDANCE2);
        lectureName.clear();
        courseName.clear();
        classRoom.clear();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
//        dataModel.initializeAttendanceFileForTableView(lectureNameFrom1);
        data = dataModel.getAttendanceArray();

        studentName.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().get(0)));
        univID.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().get(1)));
        studentIsPresent.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().get(6)));
        studentIsPresent.setCellFactory(TextFieldTableCell.forTableColumn());
        tableView.setEditable(true);

        lectureName.setText(lectureNameFrom1);
        classRoom.setText(dataModel.getLectureByName(lectureNameFrom1).getClassRoom());
        Course course = dataModel.getLectureByName(lectureNameFrom1).getCourse();
        courseName.setText(course.getCourseName());

        lectureName.setEditable(false);
        courseName.setEditable(false);
        classRoom.setEditable(false);

        for (String s : data) {
            if (s.contains(lectureNameFrom1)) {
                String[] ss = s.split(", ");
                ObservableList<String> row = FXCollections.observableArrayList(ss);
                tableView.getItems().add(row);
            }
        }

        numberOfStudent.setText(String.valueOf(tableView.getItems().size()));

        ObservableList<ObservableList<String>> items = tableView.getItems();
        double sum = getSum(items);
        percentage.setText(String.valueOf((sum / tableView.getItems().size()) * 100));
        numberOfStudent.setEditable(false);
        percentage.setEditable(false);

        studentIsPresent.setOnEditCommit(event -> {
            int rowIndex = event.getTablePosition().getRow();
            String newValue = event.getNewValue();
            ObservableList<String> row = tableView.getItems().get(rowIndex);
            row.set(6, newValue);

            // Retrieve the corresponding univID value
            String univIDValue = row.get(1);

            dataModel.editPresent(univIDValue, lectureNameFrom1, newValue);
            ObservableList<ObservableList<String>> items1 = tableView.getItems();
            double newSum = getSum(items1);
            percentage.setText(String.valueOf((newSum / tableView.getItems().size()) * 100));
            tableView.refresh();
        });
    }

    /**
     * Calculates the sum of the isPresent values in the table.
     *
     * items The list of table items
     * The sum of isPresent values
     */
    private static double getSum(ObservableList<ObservableList<String>> items) {
        double sum = 0;
        for (ObservableList<String> row : items) {
            String isPresent = row.get(6);
            sum += Integer.parseInt(isPresent);
        }
        return sum;
    }

    @FXML
    private void onSearch(ActionEvent event) {
        String searchText = searchTextField.getText().toLowerCase();
        tableView.getItems().clear();

        for (String s : data) {
            if (s.contains(lectureNameFrom1)) {
                String[] ss = s.split(", ");
                ObservableList<String> row = FXCollections.observableArrayList(ss);
                if (row.get(0).toLowerCase().contains(searchText) ||
                        row.get(1).toLowerCase().contains(searchText) ||
                        row.get(6).toLowerCase().contains(searchText)) {
                    tableView.getItems().add(row);
                }
            }
        }
    }
}
