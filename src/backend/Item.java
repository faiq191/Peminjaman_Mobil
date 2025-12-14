/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

/**
 *
 * @author Faiq
 */
public abstract class Item {
    protected String nama;
    protected double harga;
    
    public abstract double hitungTotal(int lama);
}
