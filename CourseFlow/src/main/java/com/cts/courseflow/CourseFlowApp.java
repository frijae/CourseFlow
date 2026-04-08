package com.cts.courseflow;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Objects;
import java.util.logging.Logger;

/**
 * Class Name: CourseFlowApp
 * Purpose:
 * Main entry point of the CourseFlow application. Handles launching the app,
 * loading the login screen, switching scenes, and checking database connection.
 * Authors: Jaedon Rahim & Narissa Beddoe
 * Version: v15
 */

public class CourseFlowApp extends Application {

    private static final Logger logger = Logger.getLogger(CourseFlowApp.class.getName());

    DatabaseConnection dc = new DatabaseConnection();

    private static Stage currentStg;

    // Initializes the main window and loads the login screen
    @Override
    public void start(Stage primaryStage) throws IOException {

        currentStg = primaryStage;
        primaryStage.setResizable(false);

        FXMLLoader fxmlLoader = new FXMLLoader(
                CourseFlowApp.class.getResource("courseflow-app-view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load());

        primaryStage.setTitle("CourseFlow Application: User Login");
        primaryStage.setWidth(1000);
        primaryStage.setHeight(600);
        primaryStage.setScene(scene);
        primaryStage.show();

        try {
            String query = "SELECT * FROM tblUser";
            dc.rst = dc.stat.executeQuery(query);

            while (dc.rst.next()) {
                System.out.print(dc.rst.getInt("userid"));
                System.out.print("  ");
                System.out.print(dc.rst.getString("username"));
                System.out.print("  ");
                System.out.print(dc.rst.getString("password"));
                System.out.print("  ");
                System.out.println(dc.rst.getString("userRole"));
            }

        } catch (SQLException e) {
            logger.severe("An error occurred: Database connectivity failed");
            logger.severe(e.toString());
            System.exit(0);
        }
    }

    // Changes the current scene
    public void changeScene(String fxml, Integer sWidth, Integer sHeight) throws IOException {

        Parent pane = FXMLLoader.load(
                Objects.requireNonNull(getClass().getResource(fxml))
        );

        switch (fxml) {

            case "dashboard-view.fxml":
                currentStg.setTitle("CourseFlow: Application Dashboard");
                break;

            case "register-view.fxml":
                currentStg.setTitle("CourseFlow: Register new User");
                break;

            case "comptiasecurity-view.fxml":
                currentStg.setTitle("CourseFlow: COMPTIA Security+ Course");
                break;

            case "comptiaserver-view.fxml":
                currentStg.setTitle("CourseFlow: COMPTIA Server+ Course");
                break;

            case "computerliteracy-view.fxml":
                currentStg.setTitle("CourseFlow: Computer Literacy Course");
                break;

            case "courseflow-app-view.fxml":
                currentStg.setTitle("CourseFlow: User Login");
                break;

            case "computerliteracy-timetable-view.fxml":
                currentStg.setTitle("CourseFlow: Computer Literacy Timetable");
                break;

            case "comptiasecurity-timetable-view.fxml":
                currentStg.setTitle("CourseFlow: COMPTIA Security+ Timetable");
                break;

            case "comptiaserver-timetable-view.fxml":
                currentStg.setTitle("CourseFlow: COMPTIA Server+ Timetable");
                break;
        }

        currentStg.setWidth(sWidth);
        currentStg.setHeight(sHeight);
        currentStg.getScene().setRoot(pane);
    }

    // Launches the application
    public static void main(String[] args) {
        launch();
    }
}