/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CourierRepository {

    public void addCourier(Courier courier) {
        Connect connect = new Connect();

        try {
            String sql = "INSERT INTO couriers (name, phone) VALUES (?, ?)";
            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);

            stmt.setString(1, courier.getName());
            stmt.setString(2, courier.getPhone());

            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }
    }

    public ArrayList<Courier> getAllCouriers() {
        ArrayList<Courier> couriers = new ArrayList<>();
        Connect connect = new Connect();

        try {
            String sql = "SELECT * FROM couriers";
            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Courier courier = new Courier(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone")
                );

                couriers.add(courier);
            }

            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }

        return couriers;
    }
public void updateCourier(Courier courier) {
        Connect connect = new Connect();

        try {
            String sql = "UPDATE couriers SET name = ?, phone = ? WHERE id = ?";
            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);

            stmt.setString(1, courier.getName());
            stmt.setString(2, courier.getPhone());
            stmt.setInt(3, courier.getId());

            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }
    }

    public void deleteCourier(int id) {
        Connect connect = new Connect();

        try {
            String sql = "DELETE FROM couriers WHERE id = ?";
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

    public ArrayList<Courier> searchCouriers(String name) {
        ArrayList<Courier> couriers = new ArrayList<>();
        Connect connect = new Connect();

        try {
            String sql = "SELECT * FROM couriers WHERE name LIKE ? OR phone LIKE ?";
            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);

            stmt.setString(1, "%" + name + "%");
            stmt.setString(2, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Courier courier = new Courier(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone")
                );

                couriers.add(courier);
            }
rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }

        return couriers;
    }
}