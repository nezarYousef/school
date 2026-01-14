package com.example.projectfx.controller;

import com.example.projectfx.Navigation;
import com.example.projectfx.models.DataModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.SplitPane;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ImportFileController {

    @FXML
    private SplitPane splitPane;
    Navigation navigation = new Navigation();
    DataModel dataModel = new DataModel();

    private String path;
    private String header;

    /**
     * Navigates back to the record attendance view.
     * actionEvent The event triggered by clicking the back button.
     */
    public void onBack(ActionEvent actionEvent) {
        navigation.navigateTo(splitPane, navigation.RECORDE_ATTENDANCE);
    }

    /**
     * Allows the user to choose a file from the file system.
     * Checks if the selected file is a CSV file.
     * Reads the contents of the CSV file and stores them in the data model.
     * Displays an alert message indicating whether the file was imported successfully or not.
     * actionEvent The event triggered by clicking the choose file button.
     */
    @FXML
    public void chooseFile(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(null);
        path = file.toURI().toString();
        if (path != null) {
            path = path.replaceAll("file:/", "");
            if (path.contains(".csv")) {
                File csvFile = new File(path);
                if (csvFile.exists()) {
                    ArrayList<String> idsArray = new ArrayList<>();
                    try (Scanner scanner = new Scanner(csvFile)) {
                        if (scanner.hasNextLine()) {
                            header = scanner.nextLine();
                            RecordeAttendanceController.lectureNameFrom1 = header;
                            dataModel.initializeAttendanceFile(header);
                        }
                        while (scanner.hasNext()) {
                            String line = scanner.nextLine();
                            idsArray.add(line);
                        }
                        for (String s : idsArray) {
                            dataModel.addAttendance(header, s);
                        }

                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                    }
                } else {
                    navigation.alert("The File does not exist", "");
                }
            } else {
                navigation.alert("IT IS NOT A CSV FILE!", "Please make sure that your file extension is .csv");
            }
        }
    }
}
