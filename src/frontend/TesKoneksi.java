/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package frontend;

import backend.DBConnection;
import java.sql.Connection;

/**
 *
 * @author Daffa
 */

public class TesKoneksi {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            if (conn != null) {
                System.out.println("✅ MANTAP! Koneksi ke Database BERHASIL!");
            } else {
                System.out.println("❌ GAGAL! Method getConnection() balikin null.");
            }
        } catch (Exception e) {
            System.out.println("❌ ERROR PARAH! Cek pesan di bawah ini:");
            e.printStackTrace();
        }
    }
}