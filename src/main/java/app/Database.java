/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author user
 */
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class Database {

    public static void createTables() {
        Connect connect = new Connect();
        Connection conn = connect.getConnection();

        try {
            Statement stmt = conn.createStatement();

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS customers (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "phone TEXT NOT NULL, " +
                "address TEXT NOT NULL)"
            );

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS couriers (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "phone TEXT NOT NULL)"
            );

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS shipments (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "sender TEXT NOT NULL, " +
                "receiver TEXT NOT NULL, " +
                "address TEXT NOT NULL, " +
                "status TEXT NOT NULL, " +
                "price REAL NOT NULL, " +
                "courier_id INTEGER, " +
                "FOREIGN KEY (courier_id) REFERENCES couriers(id))"
            );

            System.out.println("Database tables created successfully!");

            stmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }
    }
}
