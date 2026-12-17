/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package app;

/**
 *
 * @author user
 */



public class Main {
    public static void main(String[] args) {
        Database.createTables();
        DataInitializer.insertSampleData();


        java.awt.EventQueue.invokeLater(() -> {
            new MainForm().setVisible(true);
        });
    }
}