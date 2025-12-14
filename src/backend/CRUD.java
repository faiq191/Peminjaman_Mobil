/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

import java.util.List;


/**
 *
 * @author Faiq
 */
public interface CRUD<T> {
    void insert(T data);
    List<T> getAll();
}
