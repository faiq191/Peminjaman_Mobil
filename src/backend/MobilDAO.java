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
public class MobilDAO implements CRUD<Mobil> {
    
     @Override
    public void insert(Mobil m) {
        String sql = "INSERT INTO mobil (nama_mobil, harga_per_hari) VALUES (?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, m.getNama());
            ps.setDouble(2, m.getHarga());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Mobil> getAll() {
        List<Mobil> list = new ArrayList<>();
        String sql = "SELECT * FROM mobil";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Mobil m = new Mobil();
                m.setId(rs.getInt("id_mobil"));
                m.setNama(rs.getString("nama_mobil"));
                m.setHarga(rs.getDouble("harga_per_hari"));
                list.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    
    // Update
    public void update(Mobil m) {
        String sql = "UPDATE mobil SET nama_mobil=?, harga_per_hari=? WHERE id_mobil=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, m.getNama());
            ps.setDouble(2, m.getHarga());
            ps.setInt(3, m.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Delete //
    public void delete(int id) {
        String sql = "DELETE FROM mobil WHERE id_mobil=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
