package com.cts.courseflow;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/**
 * Class Name: ComputerLiteracyTimetableController
 * Purpose: Handles viewing and downloading Computer Literacy timetable.
 * Authors: Jaedon Rahim & Narissa Beddoe
 * Version: v15
 */

public class ComputerLiteracyTimetableController {
    @FXML
    public Button btnReturn;
    public Button btnDownload;

    @FXML
    private void returntodashboard() throws IOException {
        // Navigate back to dashboard
        new CourseFlowApp().changeScene("dashboard-view.fxml", 1000, 600);
    }

    @FXML
    private void download() throws IOException {
        // Save timetable image using file chooser
        FileChooser choosetimetable = new FileChooser();
        choosetimetable.setInitialFileName("Computer Literacy Timetable.png");

        File timetable = choosetimetable.showSaveDialog(btnDownload.getScene().getWindow());
        if (timetable != null) {
            // Copy image from resources to selected location
            try (InputStream is = getClass().getResourceAsStream("/img/computerliteracytimetable.png")) {
                assert is != null;
                Files.copy(is, timetable.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }
}