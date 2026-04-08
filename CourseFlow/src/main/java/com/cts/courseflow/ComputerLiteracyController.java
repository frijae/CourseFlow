package com.cts.courseflow;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Class Name: ComputerLiteracyController
 * Purpose: Handles registration of students for Computer Literacy course.
 * Authors: Jaedon Rahim & Narissa Beddoe
 * Version: v15
 */

public class ComputerLiteracyController {
    public TextField tBoxFName;
    public TextField tBoxLName;
    public Button btnRegister;
    public Button btnReturn;
    public Button btnReset;

    @FXML
    private void gotodashboard() throws IOException {
        // Navigate back to dashboard
        new CourseFlowApp().changeScene("dashboard-view.fxml", 1000, 600);
    }

    @FXML
    private void register() {
        // Register or update student course
        String firstName = tBoxFName.getText();
        String lastName = tBoxLName.getText();

        if (firstName.isEmpty() || lastName.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing Fields", "Please enter both first name and last name.");
            return;
        }

        try {
            DatabaseConnection dc = new DatabaseConnection();
            String checkQuery = "SELECT studentid FROM tblstudent WHERE studentfirstname=? AND studentlastname=?";
            dc.ps = dc.con.prepareStatement(checkQuery);
            dc.ps.setString(1, firstName);
            dc.ps.setString(2, lastName);
            dc.rst = dc.ps.executeQuery();

            if (dc.rst.next()) {
                int studentId = dc.rst.getInt("studentid");
                String updateQuery = "UPDATE tblstudent SET studentcourse=?, studenttype=?, studentactive=? WHERE studentid=?";
                dc.ps = dc.con.prepareStatement(updateQuery);
                dc.ps.setString(1, "Computer Literacy");
                dc.ps.setString(2, "Full-Time Student");
                dc.ps.setInt(3, 1);
                dc.ps.setInt(4, studentId);
                int success = dc.ps.executeUpdate();
                if (success > 0) showAlert(Alert.AlertType.INFORMATION, "Course Registered", "Student course updated successfully!");
            } else {
                showAlert(Alert.AlertType.ERROR, "Student Not Found", "No student exists with that name. Please register first.");
            }

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Update Failed", e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void reset() {
        // Clear input fields
        tBoxFName.setText("");
        tBoxLName.setText("");
    }

    private void showAlert(Alert.AlertType type, String header, String message) {
        // Helper method for alerts
        Alert alert = new Alert(type);
        alert.setTitle("CourseFlow");
        alert.setHeaderText(header);
        alert.setContentText(message);
        alert.showAndWait();
    }
}