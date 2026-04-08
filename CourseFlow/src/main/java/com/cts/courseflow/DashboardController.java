package com.cts.courseflow;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.IOException;

/**
 * Class Name: DashboardController
 * Purpose:
 * Handles dashboard operations such as viewing students, deleting students,
 * assigning courses, and navigating between different scenes.
 * Authors: Jaedon Rahim & Narissa Beddoe
 * Version: v15
 */

public class DashboardController {

    @FXML private Button btnView;
    @FXML private Button btnDeleteStudent;
    @FXML private Button btnAssignCourse;

    @FXML private TextField tBoxStudentId;
    @FXML private ComboBox<String> cBoxCourse;

    // Initializes course dropdown
    @FXML
    public void initialize() {
        cBoxCourse.getItems().addAll(
                "Computer Literacy",
                "CompTIA Security+",
                "CompTIA Server+"
        );
    }

    // Logs user out to login screen
    @FXML
    private void logout() throws IOException {
        new CourseFlowApp().changeScene("courseflow-app-view.fxml", 1000, 600);
    }

    // Displays all students
    @FXML
    private void view() {
        DatabaseConnection dc = new DatabaseConnection();

        try {
            String query = "SELECT studentid, studentfirstname, studentlastname, studentcourse FROM tblstudent";

            dc.ps = dc.con.prepareStatement(query);
            dc.rst = dc.ps.executeQuery();

            StringBuilder result = new StringBuilder();

            while (dc.rst.next()) {
                result.append("ID: ").append(dc.rst.getInt("studentid"))
                        .append("\nName: ")
                        .append(dc.rst.getString("studentfirstname"))
                        .append(" ")
                        .append(dc.rst.getString("studentlastname"))
                        .append("\nCourse: ")
                        .append(dc.rst.getString("studentcourse"))
                        .append("\n----------------------\n");
            }

            if (result.length() == 0) {
                result.append("No students found");
            }

            showAlert("Students", result.toString());

        } catch (Exception e) {
            showError("Failed to fetch students");
        }
    }

    // Deletes a student by ID
    @FXML
    private void deleteStudent() {
        DatabaseConnection dc = new DatabaseConnection();

        try {
            int studentId = Integer.parseInt(tBoxStudentId.getText());

            String query = "DELETE FROM tblstudent WHERE studentid = ?";
            dc.ps = dc.con.prepareStatement(query);
            dc.ps.setInt(1, studentId);

            int success = dc.ps.executeUpdate();

            if (success > 0) {
                showAlert("Success", "Student deleted successfully");
            } else {
                showAlert("Info", "No student found with that ID");
            }

        } catch (Exception e) {
            showError("Invalid ID or database error");
        }
    }

    // Assigns a course to a student
    @FXML
    private void assignCourse() {

        DatabaseConnection dc = new DatabaseConnection();

        try {
            int studentId = Integer.parseInt(tBoxStudentId.getText());
            String course = cBoxCourse.getValue();

            if (course == null) {
                showError("Please select a course");
                return;
            }

            String query = "UPDATE tblstudent SET studentcourse = ? WHERE studentid = ?";
            dc.ps = dc.con.prepareStatement(query);
            dc.ps.setString(1, course);
            dc.ps.setInt(2, studentId);

            int success = dc.ps.executeUpdate();

            if (success > 0) {
                showAlert("Success", "Course assigned successfully");
            } else {
                showAlert("Info", "Student not found");
            }

        } catch (Exception e) {
            showError("Error assigning course");
        }
    }

    // Navigation methods
    @FXML
    private void gotocomputerl() throws IOException {
        new CourseFlowApp().changeScene("computerliteracy-view.fxml", 1000, 600);
    }

    @FXML
    private void gotocomsecurity() throws IOException {
        new CourseFlowApp().changeScene("comptiasecurity-view.fxml", 1000, 600);
    }

    @FXML
    private void gotocomserver() throws IOException {
        new CourseFlowApp().changeScene("comptiaserver-view.fxml", 1000, 600);
    }

    @FXML
    private void viewcomputerliteracy() throws IOException {
        new CourseFlowApp().changeScene("computerliteracy-timetable-view.fxml", 1000, 600);
    }

    @FXML
    private void viewcomptiasecurity() throws IOException {
        new CourseFlowApp().changeScene("comptiasecurity-timetable-view.fxml", 1000, 600);
    }

    @FXML
    private void viewcomptiaserver() throws IOException {
        new CourseFlowApp().changeScene("comptiaserver-timetable-view.fxml", 1000, 600);
    }

    // Shows information alert
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("CourseFlow");
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Shows error alert
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Operation Failed");
        alert.setContentText(message);
        alert.showAndWait();
    }
}