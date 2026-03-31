/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatefulEjbClass.java to edit this template
 */
package EJB;

import jakarta.ejb.Stateful;
import java.sql.*;
/**
 *
 * @author root
 */
@Stateful
public class VisitCounterBean implements VisitCounterBeanLocal {

    private int localCount = 0;   // Maintains session state

    private final String URL = "jdbc:mysql://localhost:3306/visit_db";
    private final String USER = "root";
    private final String PASSWORD = "root";
    
    @Override
    public int recordVisit(String ipAddress) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        localCount++;   // Increase count for this client session

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            // Check if IP exists
            PreparedStatement ps1 = con.prepareStatement(
                "SELECT visit_count FROM page_visit WHERE ip_address=?");
            ps1.setString(1, ipAddress);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                int dbCount = rs.getInt("visit_count") + 1;

                PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE page_visit SET visit_count=? WHERE ip_address=?");
                ps2.setInt(1, dbCount);
                ps2.setString(2, ipAddress);
                ps2.executeUpdate();
            } else {
                PreparedStatement ps3 = con.prepareStatement(
                    "INSERT INTO page_visit(ip_address, visit_count) VALUES(?,?)");
                ps3.setString(1, ipAddress);
                ps3.setInt(2, 1);
                ps3.executeUpdate();
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return localCount;
    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    
}
