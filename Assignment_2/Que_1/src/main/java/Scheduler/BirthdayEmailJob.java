/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Scheduler;

import Servlet.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author root
 */
public class BirthdayEmailJob {
     public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT email, username FROM user_master WHERE DAY(dob)=DAY(CURDATE()) AND MONTH(dob)=MONTH(CURDATE())";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                String email = rs.getString("email");
                String name = rs.getString("username");

                System.out.println("Sending Birthday Mail to: " + email);
                System.out.println("Happy Birthday " + name);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
