/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

/**
 *
 * @author Faiq
 */
public class Mobil extends Item{
    private int id;
    
    @Override
    public double hitungTotal(int lama){
        return lama * harga;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    // Daffa
@Override
public String toString() {
    return this.nama; // Ini bikin ComboBox menampilkan nama mobilnya
}

}
