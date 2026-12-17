/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

public class Shipment {

    private int id;
    private String sender;
    private String receiver;
    private String address;
    private String status;
    private double price;
    private int courierId;

    public Shipment(int id, String sender, String receiver,
                    String address, String status, double price,
                    int courierId) {

        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.address = address;
        this.status = status;
        this.price = price;
        this.courierId = courierId;
    }

    public int getId() {
        return id;
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public String getAddress() {
        return address;
    }

    public String getStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }

    public int getCourierId() {
        return courierId;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCourierId(int courierId) {
        this.courierId = courierId;
    }
}
