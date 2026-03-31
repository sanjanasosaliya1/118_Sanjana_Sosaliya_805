/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package EJB;

import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author root
 */
@Local
public interface StoreBeanLocal {
    // Category CRUD
    void addCategory(String name);
    void updateCategory(int id, String name);
    void deleteCategory(int id);
    List<String> getAllCategories();

    // Product CRUD
    void addProduct(String name, double price, int stock, int categoryId);
    void updateProduct(int id, String name, double price, int stock, int categoryId);
    void deleteProduct(int id);
    List<String> getAllProducts();
}
