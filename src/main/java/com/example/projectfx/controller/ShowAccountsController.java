package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.Account;
import com.example.projectfx.models.DataModel;
import com.example.projectfx.models.Lecturer;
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

public class ShowAccountsController implements Initializable {
    @FXML
    private SplitPane splitPane;
    @FXML
    private TableView <Account>tableView;
    @FXML
    private TableColumn lecturerName;
    @FXML
    private TableColumn password;
    @FXML
    private TableColumn accountCourses;
    @FXML
    private TextField researchTextFeald;

    Navigation navigation =new Navigation();
    DataModel dataModel= new DataModel();


    /**
     * Navigates back to the manager show view.
     */

    public void onBackBtn(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane,navigation.MANAGER_SHOW);

    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        lecturerName.setCellValueFactory(new PropertyValueFactory<>("LecturerName"));
        password.setCellValueFactory(new PropertyValueFactory<>("password"));
        accountCourses.setCellValueFactory(new PropertyValueFactory<>("accountCourses"));
        tableView.setItems(FXCollections.observableArrayList(dataModel.getAccounts()));
        FilteredList<Account> filteredList=new FilteredList<>(FXCollections.observableArrayList(dataModel.getAccounts()), b->true);
        researchTextFeald.textProperty().addListener ((observable, oldValue, newValue)->{
            filteredList.setPredicate(Account->{
                if (newValue.isEmpty()||newValue.isBlank()||newValue==null){
                    return true;
                }
                String s =newValue.toLowerCase();
                if (Account.getLecturerName().toLowerCase().indexOf(s)>-1){
                    return true;
                }else if (Account.getPassword().toLowerCase().indexOf(s)>-1){
                    return true;
                }
                else
                    return false;
            });
        });
        SortedList<Account> sortedList=new SortedList<>(filteredList);
        sortedList.comparatorProperty().bind(tableView.comparatorProperty());
        lecturerName.setCellFactory(TextFieldTableCell.<Account> forTableColumn());
        lecturerName.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Lecturer, String>>() {

            @Override
            public void handle(TableColumn.CellEditEvent<Lecturer, String> event) {
                final String value = event.getNewValue() != null ? event.getNewValue() : event.getOldValue();
                ((Lecturer) event.getTableView().getItems().get(event.getTablePosition().getRow())).setLecturerName(value);
                tableView.refresh();
            }
        });
        password.setCellFactory(TextFieldTableCell.<Account> forTableColumn());
        password.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Account, String>>() {

            @Override
            public void handle(TableColumn.CellEditEvent<Account, String> event) {
                final String value = event.getNewValue() != null ? event.getNewValue() : event.getOldValue();
                ((Account) event.getTableView().getItems().get(event.getTablePosition().getRow())).setPassword(value);
                tableView.refresh();
            }
        });

        tableView.setItems(sortedList);
    }
}
