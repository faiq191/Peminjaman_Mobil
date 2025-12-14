/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


/**
 *
 * @author Daffa
 */
public class FormMobil extends JFrame {
    // Komponen
    private JTextField txtNama;
    private JTextField txtHarga;
    private JButton btnSimpan, btnHapus, btnRefresh;
    private JTable tableMobil;
    private DefaultTableModel tableModel;
    private MobilDAO mobilDAO;

    public FormMobil() {
        mobilDAO = new MobilDAO();
        initComponents();
        loadData(); // Load data saat form dibuka
    }

    private void initComponents() {
        setTitle("Master Data Mobil");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- PANEL INPUT (ATAS) ---
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelInput.add(new JLabel("Nama Mobil:"));
        txtNama = new JTextField();
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Harga Sewa / Hari:"));
        txtHarga = new JTextField();
        panelInput.add(txtHarga);

        btnSimpan = new JButton("Simpan Mobil");
        btnHapus = new JButton("Hapus Terpilih");
        
        JPanel panelTombol = new JPanel(new FlowLayout());
        panelTombol.add(btnSimpan);
        panelTombol.add(btnHapus);
        
        // --- PANEL TABEL (TENGAH) ---
        String[] columns = {"ID", "Nama Mobil", "Harga/Hari"};
        tableModel = new DefaultTableModel(columns, 0);
        tableMobil = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableMobil);

        // --- SUSUN LAYOUT ---
        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(panelInput, BorderLayout.CENTER);
        topContainer.add(panelTombol, BorderLayout.SOUTH);

        add(topContainer, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --- EVENT LISTENER (LOGIKA TOMBOL) ---
        
        // 1. Tombol Simpan
        btnSimpan.addActionListener(e -> {
            try {
                Mobil m = new Mobil();
                m.setNama(txtNama.getText());
                m.setHarga(Double.parseDouble(txtHarga.getText()));
                
                mobilDAO.insert(m); // Panggil backend
                
                loadData(); // Refresh tabel
                kosongkanForm();
                JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // 2. Tombol Hapus
        btnHapus.addActionListener(e -> {
            int selectedRow = tableMobil.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                mobilDAO.delete(id); // Panggil backend
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih baris yang mau dihapus dulu!");
            }
        });
    }

    private void loadData() {
        // Hapus data lama di tabel
        tableModel.setRowCount(0);
        
        // Ambil data dari database via DAO
        for (Mobil m : mobilDAO.getAll()) {
            Object[] row = {m.getId(), m.getNama(), String.format("Rp %,.0f", m.getHarga()).replace(',', '.')};
            tableModel.addRow(row);
        }
    }

    private void kosongkanForm() {
        txtNama.setText("");
        txtHarga.setText("");
    }
}