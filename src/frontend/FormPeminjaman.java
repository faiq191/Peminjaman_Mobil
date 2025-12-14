/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package frontend;

import backend.*;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;


/**
 *
 * @author Daffa
 */

public class FormPeminjaman extends JFrame {
    private JComboBox<Mobil> comboMobil; // Dropdown isinya Object Mobil
    private JTextField txtLama;
    private JButton btnPinjam;
    private JTable tablePeminjaman;
    private DefaultTableModel tableModel;
    
    private MobilDAO mobilDAO;
    private PeminjamanDAO peminjamanDAO;

    public FormPeminjaman() {
        mobilDAO = new MobilDAO();
        peminjamanDAO = new PeminjamanDAO();
        initComponents();
        loadComboData();
        loadTableData();
    }

    private void initComponents() {
        setTitle("Transaksi Peminjaman");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- PANEL INPUT ---
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelInput.add(new JLabel("Pilih Mobil:"));
        comboMobil = new JComboBox<>();
        panelInput.add(comboMobil);

        panelInput.add(new JLabel("Lama Pinjam (Hari):"));
        txtLama = new JTextField();
        panelInput.add(txtLama);

        btnPinjam = new JButton("Proses Peminjaman");
        
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelTombol.add(btnPinjam);

        // --- PANEL TABEL HISTORY ---
        String[] columns = {"ID Pinjam", "Nama Mobil", "Tgl Pinjam", "Lama", "Total Biaya"};
        tableModel = new DefaultTableModel(columns, 0);
        tablePeminjaman = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tablePeminjaman);

        // --- LAYOUT ---
        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(panelInput, BorderLayout.CENTER);
        topContainer.add(panelTombol, BorderLayout.SOUTH);

        add(topContainer, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --- LOGIKA TOMBOL ---
        btnPinjam.addActionListener(e -> {
            try {
                Mobil selectedMobil = (Mobil) comboMobil.getSelectedItem();
                int lama = Integer.parseInt(txtLama.getText());

                // Buat Object Peminjaman
                Peminjaman p = new Peminjaman();
                p.setMobil(selectedMobil);
                p.setLamaPinjam(lama);
                p.setTanggalPinjam(new Date()); // Set tanggal hari ini (otomatis)
                
                // Backend (DAO) akan otomatis hitung total biaya di dalam method insert()
                // Cek logic PeminjamanDAO.java kamu, dia panggil hitungTotal()
                peminjamanDAO.insert(p);

                JOptionPane.showMessageDialog(this, "Peminjaman Berhasil!");
                loadTableData(); // Refresh history
                txtLama.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Lama pinjam harus angka!");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }

    private void loadComboData() {
        // Isi dropdown dengan object Mobil dari database
        comboMobil.removeAllItems();
        for (Mobil m : mobilDAO.getAll()) {
            comboMobil.addItem(m); 
            // NOTE: Agar yang tampil nama mobil, pastikan sudah tambah toString() di Mobil.java
        }
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        for (Peminjaman p : peminjamanDAO.getAll()) {
            Object[] row = {
                p.getId(),
                p.getMobil().getNama(), // Nama Mobil
                p.getTanggalPinjam(),
                p.getLamaPinjam() + " hari",
                // GANTI BARIS INI (Format Rupiah):
                String.format("Rp %,.0f", p.getTotalBiaya()).replace(',', '.')
            };
            tableModel.addRow(row);
        }
    }
}