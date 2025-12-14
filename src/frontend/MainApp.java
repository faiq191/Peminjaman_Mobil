/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package frontend;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Daffa
 */

public class MainApp extends JFrame {
    public MainApp() {
        setTitle("Sistem Rental Mobil");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2, 1, 10, 10));

        JButton btnFormMobil = new JButton("Kelola Data Mobil");
        JButton btnFormPinjam = new JButton("Transaksi Peminjaman");

        btnFormMobil.addActionListener(e -> new FormMobil().setVisible(true));
        btnFormPinjam.addActionListener(e -> new FormPeminjaman().setVisible(true));

        add(btnFormMobil);
        add(btnFormPinjam);
    }

    public static void main(String[] args) {
        // Bikin tampilan ala Windows/Mac asli (optional)
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        
        SwingUtilities.invokeLater(() -> {
            new MainApp().setVisible(true);
        });
    }
}