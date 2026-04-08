package com.cts.courseflow;
import java.sql.*;
import java.util.logging.Logger;

/**
 * Class Name: DatabaseConnection
 * Purpose:
 * Handles connection to the MySQL database and provides access to
 * SQL execution objects such as Statement, PreparedStatement, and ResultSet.
 * Authors: Jaedon Rahim & Narissa Beddoe
 * Version: v15
 */

public class DatabaseConnection {

    protected Connection con = null;
    protected Statement stat = null;
    protected PreparedStatement ps = null;
    protected ResultSet rst = null;

    private static final Logger logger = Logger.getLogger(DatabaseConnection.class.getName());

    // Constructor initializes database connection
    DatabaseConnection() {
        createConnection();
    }

    // Creates connection to database
    public void createConnection() {
        try {
            String JDBC_URL = "JDBC:mysql://localhost:3306/courseflow";
            con = DriverManager.getConnection(JDBC_URL, "root", "mysql");

            stat = con.createStatement();

        } catch (SQLException e) {
            logger.severe("An error occurred: Database connectivity failed");
            logger.severe(e.toString());
            System.exit(0);
        }
    }
}