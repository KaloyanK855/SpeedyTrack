/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {

    private Connection conn;

    public Connect() {
        try {
           conn = DriverManager.getConnection("jdbc:sqlite:speedytrack.db");

try (java.sql.Statement stmt = conn.createStatement()) {
    stmt.execute("PRAGMA foreign_keys = ON");
}

System.out.println("Successfully connected to database!");
        } catch (SQLException e) {
            throw new RuntimeException("Database connection failed!", e);
        }
    }

    public Connection getConnection() {
        return conn;
    }

    public void close() {
        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}