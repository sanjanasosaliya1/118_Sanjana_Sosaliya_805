/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package que_6;

import java.sql.*;
import java.util.*;
/**
 *
 * @author root
 */

class Category {
    int id;
    String name;
    int parentId;
    List<Category> children = new ArrayList<>();

    public Category(int id, String name, int parentId) {
        this.id = id;
        this.name = name;
        this.parentId = parentId;
    }
}


public class Que_6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         String url = "jdbc:mysql://localhost:3306/CategoryDB";
        String user = "root";
        String password = "root";

        Map<Integer, Category> categoryMap = new HashMap<>();
        List<Category> roots = new ArrayList<>();

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT category_id, category_name, parent_category_id FROM Category_Master");

            // Step 1: Load all categories into map
            while (rs.next()) {
                int id = rs.getInt("category_id");
                String name = rs.getString("category_name");
                int parentId = rs.getInt("parent_category_id");
                if (rs.wasNull()) parentId = -1; // Root category
                Category cat = new Category(id, name, parentId);
                categoryMap.put(id, cat);
            }

            // Step 2: Build tree
            for (Category cat : categoryMap.values()) {
                if (cat.parentId == -1) {
                    roots.add(cat); // Root category
                } else {
                    Category parent = categoryMap.get(cat.parentId);
                    if (parent != null) {
                        parent.children.add(cat);
                    }
                }
            }

            // Step 3: Print tree
            for (Category root : roots) {
                printCategory(root, 0);
            }

            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Recursive function to print the category tree
    private static void printCategory(Category category, int level) {
        // Indentation based on level
        for (int i = 0; i < level; i++) {
            System.out.print("  ");
        }
        System.out.println("- " + category.name);

        for (Category child : category.children) {
            printCategory(child, level + 1);
        }
    }
    
}
