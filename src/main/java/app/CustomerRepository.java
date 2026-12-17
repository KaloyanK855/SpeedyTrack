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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerRepository {

    public void addCustomer(Customer customer) {
        Connect connect = new Connect();

        try {
            String sql = "INSERT INTO customers (name, phone, address) VALUES (?, ?, ?)";
            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);

            stmt.setString(1, customer.getName());
            stmt.setString(2, customer.getPhone());
            stmt.setString(3, customer.getAddress());

            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }
    }

    public ArrayList<Customer> getAllCustomers() {
        ArrayList<Customer> customers = new ArrayList<>();
        Connect connect = new Connect();

        try {
            String sql = "SELECT * FROM customers";
            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Customer customer = new Customer(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("address")
                );

                customers.add(customer);
            }
            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }

        return customers;
    }
    public Customer getCustomerByNameAndPhone(String name, String phone) {
    Connect connect = new Connect();

    try {
        String sql = "SELECT * FROM customers WHERE name = ? AND phone = ?";
        PreparedStatement stmt = connect.getConnection().prepareStatement(sql);

        stmt.setString(1, name);
        stmt.setString(2, phone);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return new Customer(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("phone"),
                rs.getString("address")
            );
        }

        rs.close();
        stmt.close();

    } catch (SQLException e) {
        System.out.println(e.getMessage());
    } finally {
        connect.close();
    }

    return null;
}

    public void updateCustomer(Customer customer) {
        Connect connect = new Connect();

        try {
            String sql = "UPDATE customers SET name = ?, phone = ?, address = ? WHERE id = ?";
            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);

            stmt.setString(1, customer.getName());
            stmt.setString(2, customer.getPhone());
            stmt.setString(3, customer.getAddress());
            stmt.setInt(4, customer.getId());

            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }
    }

    public void deleteCustomer(int id) {
        Connect connect = new Connect();

        try {
            String sql = "DELETE FROM customers WHERE id = ?";
            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);

            stmt.setInt(1, id);
            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }
    }
    public ArrayList<Customer> searchCustomers(String name) {
        ArrayList<Customer> customers = new ArrayList<>();
        Connect connect = new Connect();

        try {
          String sql = "SELECT * FROM customers "
        + "WHERE LOWER(name) LIKE LOWER(?) "
        + "OR phone LIKE ? "
        + "OR LOWER(address) LIKE LOWER(?)";

PreparedStatement stmt = connect.getConnection().prepareStatement(sql);

stmt.setString(1, "%" + name + "%");
stmt.setString(2, "%" + name + "%");
stmt.setString(3, "%" + name + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Customer customer = new Customer(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("address")
                );

                customers.add(customer);
            }

            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }

        return customers;
    }
    
}