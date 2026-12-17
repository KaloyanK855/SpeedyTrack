/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class ShipmentRepository {


    public void addShipment(Shipment shipment) {
        Connect connect = new Connect();


        try {
            String sql = "INSERT INTO shipments " +
                    "(sender, receiver, address, status, price, courier_id) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";


            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);


            stmt.setString(1, shipment.getSender());
            stmt.setString(2, shipment.getReceiver());
            stmt.setString(3, shipment.getAddress());
            stmt.setString(4, shipment.getStatus());
            stmt.setDouble(5, shipment.getPrice());
            stmt.setInt(6, shipment.getCourierId());


            stmt.executeUpdate();
            stmt.close();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }
    }


    public ArrayList<Shipment> getAllShipments() {
        ArrayList<Shipment> shipments = new ArrayList<>();
        Connect connect = new Connect();


        try {
            String sql = "SELECT * FROM shipments";
            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();


            while (rs.next()) {
                Shipment shipment = new Shipment(
                    rs.getInt("id"),
                    rs.getString("sender"),
                    rs.getString("receiver"),
                    rs.getString("address"),
                    rs.getString("status"),
                    rs.getDouble("price"),
                    rs.getInt("courier_id")
                );


                shipments.add(shipment);
            }


            rs.close();
            stmt.close();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }


        return shipments;
    }


    public void updateShipment(Shipment shipment) {
        Connect connect = new Connect();


        try {
            String sql = "UPDATE shipments SET sender = ?, receiver = ?, " +
                    "address = ?, status = ?, price = ?, courier_id = ? WHERE id = ?";


            PreparedStatement stmt = connect.getConnection().prepareStatement(sql);


            stmt.setString(1, shipment.getSender());
            stmt.setString(2, shipment.getReceiver());
            stmt.setString(3, shipment.getAddress());
            stmt.setString(4, shipment.getStatus());
            stmt.setDouble(5, shipment.getPrice());
            stmt.setInt(6, shipment.getCourierId());
            stmt.setInt(7, shipment.getId());


            stmt.executeUpdate();
            stmt.close();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            connect.close();
        }
    }


    public void deleteShipment(int id) {
        Connect connect = new Connect();


        try {
            String sql = "DELETE FROM shipments WHERE id = ?";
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


    public ArrayList<Shipment> searchShipments(String search) {
    ArrayList<Shipment> shipments = new ArrayList<>();
    Connect connect = new Connect();


    try {
        String sql = "SELECT * FROM shipments WHERE receiver LIKE ? OR CAST(id AS TEXT) LIKE ?";


        PreparedStatement stmt = connect.getConnection().prepareStatement(sql);


        stmt.setString(1, "%" + search + "%");
        stmt.setString(2, "%" + search.replace("ST-", "") + "%");


        ResultSet rs = stmt.executeQuery();


        while (rs.next()) {
            Shipment shipment = new Shipment(
                rs.getInt("id"),
                rs.getString("sender"),
                rs.getString("receiver"),
                rs.getString("address"),
                rs.getString("status"),
                rs.getDouble("price"),
                rs.getInt("courier_id")
            );


            shipments.add(shipment);
        }


        rs.close();
        stmt.close();


    } catch (SQLException e) {
        System.out.println(e.getMessage());
    } finally {
        connect.close();
    }


    return shipments;
}
    public ArrayList<Shipment> filterByStatus(String status) {
    ArrayList<Shipment> shipments = new ArrayList<>();
    Connect connect = new Connect();

    try {
        String sql = "SELECT * FROM shipments WHERE status = ?";
        PreparedStatement stmt = connect.getConnection().prepareStatement(sql);

        stmt.setString(1, status);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Shipment shipment = new Shipment(
                rs.getInt("id"),
                rs.getString("sender"),
                rs.getString("receiver"),
                rs.getString("address"),
                rs.getString("status"),
                rs.getDouble("price"),
                rs.getInt("courier_id")
            );

            shipments.add(shipment);
        }

        rs.close();
        stmt.close();

    } catch (SQLException e) {
        System.out.println(e.getMessage());
    } finally {
        connect.close();
    }

    return shipments;
}
}