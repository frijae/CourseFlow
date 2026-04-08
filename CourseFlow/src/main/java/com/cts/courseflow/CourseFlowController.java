package com.cts.courseflow;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

/**
 * Class Name: CourseFlowController
 * Purpose: Handles user login, validation, reset, and navigation.
 * Authors: Jaedon Rahim & Narissa Beddoe
 * Version: v15
 */

public class CourseFlowController implements Initializable {

    @FXML private Button btnLogin;
    @FXML private Button btnReset;
    @FXML private PasswordField tBoxPassword;
    @FXML private TextField tBoxUsername;
    @FXML private ComboBox<String> cBoxRole;
    @FXML private Label lblWrongLogin;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Populate role dropdown
        cBoxRole.setItems(FXCollections.observableArrayList("Admin", "Student"));
        cBoxRole.setStyle("-fx-font: 20px \"Ariel\";");
    }

    @FXML
    void userLogin(ActionEvent event) throws IOException, SQLException {
        // Trigger login validation
        checkLogin();
    }

    @FXML
    private void checkLogin() throws IOException, SQLException {
        // Validate login credentials against database
        CourseFlowApp app = new CourseFlowApp();
        String username = tBoxUsername.getText();
        String password = tBoxPassword.getText();
        String role = cBoxRole.getValue();

        DatabaseConnection dc = new DatabaseConnection();
        String query = "SELECT username, password, userRole, active FROM tblUser " +
                "WHERE username = ? AND password = ? AND userRole = ? AND active = 1";
        dc.ps = dc.con.prepareStatement(query);
        dc.ps.setString(1, username);
        dc.ps.setString(2, password);
        dc.ps.setString(3, role);
        dc.rst = dc.ps.executeQuery();

        if (dc.rst.next()) {
            // Credentials valid
            lblWrongLogin.setText("Credentials Authenticated");
            app.changeScene("dashboard-view.fxml", 1000, 600);
        } else if (username.isEmpty() && password.isEmpty() && role == null) {
            // Empty input
            lblWrongLogin.setTextFill(Color.BLUE);
            lblWrongLogin.setText("Please enter valid credentials.");
        } else {
            // Wrong credentials
            lblWrongLogin.setTextFill(Color.RED);
            lblWrongLogin.setText("Wrong username or password!");
        }
    }

    @FXML
    private void reset() {
        // Clear input fields
        tBoxUsername.clear();
        tBoxPassword.clear();
        cBoxRole.setValue(null);
    }

    @FXML
    void registerUser(ActionEvent event) throws IOException {
        // Go to registration screen
        new CourseFlowApp().changeScene("register-view.fxml", 1000, 600);
    }
}