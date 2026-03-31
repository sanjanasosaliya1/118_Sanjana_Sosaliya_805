/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlet;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
     private static Connection con = null;

    public static Connection getConnection() {

        try {
            if (con == null || con.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                String url = "jdbc:mysql://localhost:3306/shop_management?useSSL=false&serverTimezone=UTC";
                String user = "root";
                String password = "root";   // change if needed

                con = DriverManager.getConnection(url, user, password);
            }
        } catch (Exception e) {
            e.printStackTrace();   // VERY IMPORTANT for debugging
        }
        return con;
    }
}
