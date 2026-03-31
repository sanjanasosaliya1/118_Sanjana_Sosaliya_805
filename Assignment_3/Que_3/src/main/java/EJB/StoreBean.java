/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package EJB;

import jakarta.ejb.Stateless;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author root
 */
@Stateless
public class StoreBean implements StoreBeanLocal {

    private final String URL = "jdbc:mysql://localhost:3306/store_db";
    private final String USER = "root";
    private final String PASSWORD = "root";

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    //Category
    
    @Override
    public void addCategory(String name) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        try (Connection con = getConnection()) 
        {
            PreparedStatement ps = con.prepareStatement("INSERT INTO CategoryMaster(category_name) VALUES(?)");
            ps.setString(1, name);
            ps.executeUpdate();
        } catch(Exception e)
            { 
                e.printStackTrace();
            }
    }

    @Override
    public void updateCategory(int id, String name) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        try (Connection con = getConnection()) 
        {
            PreparedStatement ps = con.prepareStatement("UPDATE CategoryMaster SET category_name=? WHERE category_id=?");
            ps.setString(1, name);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch(Exception e)
            { 
                e.printStackTrace();
            }    
    }

    @Override
    public void deleteCategory(int id) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        try (Connection con = getConnection()) 
        {
            PreparedStatement ps = con.prepareStatement("DELETE FROM CategoryMaster WHERE category_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch(Exception e)
            { 
                e.printStackTrace();
            }   
    }

    @Override
    public List<String> getAllCategories() {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        List<String> list = new ArrayList<>();
        try (Connection con = getConnection()) 
        {
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT * FROM CategoryMaster");
            while(rs.next()) {
                list.add(rs.getInt("category_id") + " - " +
                         rs.getString("category_name"));
            }
        } catch(Exception e)
            { 
                e.printStackTrace(); 
            }
        return list;    
    }

    //Product
    
    @Override
    public void addProduct(String name, double price, int stock, int categoryId) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        try (Connection con = getConnection()) 
        {
            PreparedStatement ps = con.prepareStatement("INSERT INTO ProductMaster(product_name,price,stock,category_id) VALUES(?,?,?,?)");
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);
            ps.setInt(4, categoryId);
            ps.executeUpdate();
        } catch(Exception e)
            { 
                e.printStackTrace(); 
            }
    }

    @Override
    public void updateProduct(int id, String name, double price, int stock, int categoryId) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            try (Connection con = getConnection()) 
            {
            PreparedStatement ps = con.prepareStatement("UPDATE ProductMaster SET product_name=?,price=?,stock=?,category_id=? WHERE product_id=?");
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);
            ps.setInt(4, categoryId);
            ps.setInt(5, id);
            ps.executeUpdate();
        } catch(Exception e)
            { 
                e.printStackTrace(); 
            }
    }

    @Override
    public void deleteProduct(int id) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
      try (Connection con = getConnection()) 
      {
            PreparedStatement ps = con.prepareStatement("DELETE FROM ProductMaster WHERE product_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch(Exception e)
            { 
                e.printStackTrace(); 
            }
    }

   @Override
public List<String> getAllProducts() {
    List<String> list = new ArrayList<>();
    try (Connection con = getConnection()) {

        ResultSet rs = con.createStatement()
                          .executeQuery("SELECT * FROM ProductMaster");

        while(rs.next()) {
            String data = rs.getInt("product_id") + " - " +
                          rs.getString("product_name") +
                          " - Rs." + rs.getDouble("price") +
                          " - Stock: " + rs.getInt("stock");

            System.out.println("Fetched: " + data);  // DEBUG
            list.add(data);
        }

        System.out.println("Total Products: " + list.size()); // DEBUG

    } catch(Exception e) { 
        e.printStackTrace(); 
    }
    return list;
}

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    
}
