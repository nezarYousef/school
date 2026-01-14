package com.example.projectfx;
import com.example.projectfx.controller.RecordeAttendanceController;
import com.example.projectfx.models.DataModel;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Objects;
import java.util.Optional;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("views/login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 845, 470);
        stage.setTitle("University");
        stage.getIcons().add(new Image(Objects.requireNonNull(Main.class.getResourceAsStream("images/uni.png"))));
        stage.setScene(scene);
        stage.show();

        stage.setResizable(false);

        //Save when close
        stage.setOnCloseRequest(event -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("The program will be closed");

            alert.setHeaderText("Do you want to save the entered data?");
            alert.setContentText(null);


            ButtonType save = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
            ButtonType cancel = new ButtonType("Cancel", ButtonBar.ButtonData.FINISH);
            ButtonType do_not_save = new ButtonType("Don't Save", ButtonBar.ButtonData.CANCEL_CLOSE);

            alert.getButtonTypes().setAll(save, cancel, do_not_save);

            Optional<ButtonType> result = alert.showAndWait();

            if (result.get() == save) {
                DataModel model = new DataModel();
                model.saveStudents();
                model.saveCourses();
                model.saveAccounts();
                model.saveLectures();
                model.saveManager();
                if (RecordeAttendanceController.lectureNameFrom1!=null) {
                    model.saveAttendance(RecordeAttendanceController.lectureNameFrom1);
                }
            } else if (result.get() == cancel) {
                event.consume();
            }
        });
    }
    public static void main(String[] args) throws FileNotFoundException {
        launch();

    }

}