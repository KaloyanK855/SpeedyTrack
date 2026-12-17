/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DataInitializer {

    public static void insertSampleData() {

        Connect connect = new Connect();
        Connection conn = connect.getConnection();

        try {
            PreparedStatement check = conn.prepareStatement(
                "SELECT COUNT(*) FROM customers"
            );

            ResultSet rs = check.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                System.out.println("Sample data already exists!");
                return;
            }

            PreparedStatement customer = conn.prepareStatement(
                "INSERT INTO customers (name, phone, address) VALUES (?, ?, ?)"
            );
            customer.setString(1, "Иван Петров");
            customer.setString(2, "0888123456");
            customer.setString(3, "Варна, ул. България 10");
            customer.executeUpdate();

            customer.setString(1, "Мария Иванова");
            customer.setString(2, "0888234567");
            customer.setString(3, "Варна, ул. Преслав 5");
            customer.executeUpdate();

            customer.setString(1, "Георги Димитров");
            customer.setString(2, "0888345678");
            customer.setString(3, "София, бул. Витоша 20");
            customer.executeUpdate();

            PreparedStatement courier = conn.prepareStatement(
                "INSERT INTO couriers (name, phone) VALUES (?, ?)"
            );

            courier.setString(1, "Петър Георгиев");
            courier.setString(2, "0899123456");
            courier.executeUpdate();

            courier.setString(1, "Николай Иванов");
            courier.setString(2, "0899234567");
            courier.executeUpdate();
            PreparedStatement shipment = conn.prepareStatement(
                "INSERT INTO shipments " +
                "(sender, receiver, address, status, price, courier_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)"
            );

            shipment.setString(1, "Иван Петров");
            shipment.setString(2, "Мария Иванова");
            shipment.setString(3, "Варна, ул. Преслав 5");
            shipment.setString(4, "Изпратена");
            shipment.setDouble(5, 6.50);
            shipment.setInt(6, 1);
            shipment.executeUpdate();

            shipment.setString(1, "Мария Иванова");
            shipment.setString(2, "Георги Димитров");
            shipment.setString(3, "София, бул. Витоша 20");
            shipment.setString(4, "В процес на доставка");
            shipment.setDouble(5, 8.90);
            shipment.setInt(6, 2);
            shipment.executeUpdate();

            System.out.println("Sample data inserted successfully!");

            check.close();
            rs.close();
            customer.close();
            courier.close();
            shipment.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }
    }
}