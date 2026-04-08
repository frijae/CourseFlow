package com.cts.courseflow;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Logger;

/**
 * Class Name: RegisterController
 * Purpose: Handles registration of Admin and Student users and login creation
 * Authors: Jaedon Rahim & Narissa Beddoe
 * Version: v15
 */

public class RegisterController implements Initializable {

    private static final Logger logger = Logger.getLogger(RegisterController.class.getName());

    @FXML private Button btnRegisterUser;
    @FXML private Button btnReset;
    @FXML private Button btnReturnToLogin;

    @FXML private TextField tBoxFirstname;
    @FXML private TextField tBoxLastname;
    @FXML private TextField tBoxStreet;
    @FXML private TextField tBoxCountry;
    @FXML private TextField tBoxMobilePhone;
    @FXML private TextField tBoxPersonalEmail;
    @FXML private TextField tBoxUsername;
    @FXML private PasswordField tBoxPassword;
    @FXML private ComboBox<String> cBoxRole;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Populate role dropdown
        cBoxRole.setItems(FXCollections.observableArrayList("Admin", "Student"));
    }

    @FXML
    void register() throws IOException {
        DatabaseConnection dc = new DatabaseConnection();

        try {
            String s1 = tBoxFirstname.getText();
            String s2 = tBoxLastname.getText();
            String s3 = tBoxStreet.getText();
            String s4 = tBoxCountry.getText();
            String s5 = tBoxMobilePhone.getText();
            String s6 = tBoxPersonalEmail.getText();
            String role = cBoxRole.getValue();

            if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty() || s4.isEmpty()
                    || s5.isEmpty() || s6.isEmpty() || role == null
                    || tBoxUsername.getText().isEmpty() || tBoxPassword.getText().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Validation Error");
                alert.setHeaderText("Missing Fields");
                alert.setContentText("Please fill in ALL required fields.");
                alert.showAndWait();
                return;
            }

            String query;
            if (role.equals("Admin")) {
                // Insert staff
                query = "INSERT INTO tblStaff VALUES (null, ?, ?, ?, ?, ?, ?, ?, ?)";
                dc.ps = dc.con.prepareStatement(query);
                dc.ps.setString(1, s1);
                dc.ps.setString(2, s2);
                dc.ps.setString(3, s3);
                dc.ps.setString(4, s4);
                dc.ps.setString(5, s5);
                dc.ps.setString(6, s6);
                dc.ps.setString(7, role);
                dc.ps.setInt(8, 1);
            } else {
                // Insert student
                query = "INSERT INTO tblstudent VALUES (null, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                dc.ps = dc.con.prepareStatement(query);
                dc.ps.setString(1, s1);
                dc.ps.setString(2, s2);
                dc.ps.setString(3, s3);
                dc.ps.setString(4, s4);
                dc.ps.setString(5, s5);
                dc.ps.setString(6, s6);
                dc.ps.setString(7, "Student");
                dc.ps.setInt(8, 1);
                dc.ps.setString(9, "Unassigned");
            }

            int success = dc.ps.executeUpdate();

            if (success > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText("User Created");
                alert.setContentText("Record created successfully!");
                alert.showAndWait();
            }

            int userId = 0;
            // Get inserted user ID
            if (role.equals("Admin")) {
                query = "SELECT staffid FROM tblstaff WHERE firstname=? AND lastname=? AND email=?";
                dc.ps = dc.con.prepareStatement(query);
                dc.ps.setString(1, s1);
                dc.ps.setString(2, s2);
                dc.ps.setString(3, s6);
            } else {
                query = "SELECT studentid FROM tblstudent WHERE studentemail = ?";
                dc.ps = dc.con.prepareStatement(query);
                dc.ps.setString(1, s6);
            }

            dc.rst = dc.ps.executeQuery();
            if (dc.rst.next()) userId = dc.rst.getInt(1);

            // Create login
            query = "INSERT INTO tbluser VALUES (null, ?, ?, ?, ?, ?)";
            dc.ps = dc.con.prepareStatement(query);
            dc.ps.setString(1, tBoxUsername.getText());
            dc.ps.setString(2, tBoxPassword.getText());
            dc.ps.setString(3, role);
            dc.ps.setInt(4, userId);
            dc.ps.setInt(5, 1);
            success = dc.ps.executeUpdate();

            if (success > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText("Login Created");
                alert.setContentText("User login created successfully!");
                alert.showAndWait();
            }

        } catch (SQLException e) {
            logger.severe("Database error: " + e.getMessage());
        }

        // Refresh
        new CourseFlowApp().changeScene("register-view.fxml", 1000, 600);
    }

    @FXML
    private void reset() {
        // Clear inputs
        tBoxFirstname.clear();
        tBoxLastname.clear();
        tBoxStreet.clear();
        tBoxCountry.clear();
        tBoxMobilePhone.clear();
        tBoxPersonalEmail.clear();
        cBoxRole.setValue(null);
        tBoxUsername.clear();
        tBoxPassword.clear();
    }

    @FXML
    private void returnToLogin() throws IOException {
        // Go back to login
        new CourseFlowApp().changeScene("courseflow-app-view.fxml", 1000, 600);
    }
}