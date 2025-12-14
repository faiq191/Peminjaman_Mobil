/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Faiq
 */
public class PeminjamanDAO {

    // Insert //
    public void insert(Peminjaman p) {

        String sql = "INSERT INTO peminjaman "
                   + "(tanggal_pinjam, lama_pinjam, total_biaya, id_mobil) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            // 🔹 TRANSACTION LOGIC
            double total = p.getMobil().hitungTotal(p.getLamaPinjam());
            p.setTotalBiaya(total);

            ps.setDate(1, new java.sql.Date(p.getTanggalPinjam().getTime()));
            ps.setInt(2, p.getLamaPinjam());
            ps.setDouble(3, p.getTotalBiaya());
            ps.setInt(4, p.getMobil().getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get all //
    public List<Peminjaman> getAll() {

        List<Peminjaman> list = new ArrayList<>();

        String sql = "SELECT p.*, m.nama_mobil, m.harga_per_hari "
                   + "FROM peminjaman p "
                   + "JOIN mobil m ON p.id_mobil = m.id_mobil";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Mobil m = new Mobil();
                m.setId(rs.getInt("id_mobil"));
                m.setNama(rs.getString("nama_mobil"));
                m.setHarga(rs.getDouble("harga_per_hari"));

                Peminjaman p = new Peminjaman();
                p.setId(rs.getInt("id_peminjaman"));
                p.setMobil(m);
                p.setLamaPinjam(rs.getInt("lama_pinjam"));
                p.setTotalBiaya(rs.getDouble("total_biaya"));
                p.setTanggalPinjam(rs.getDate("tanggal_pinjam"));

                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}