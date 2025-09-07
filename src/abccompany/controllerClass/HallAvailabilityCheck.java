/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abccompany.controllerClass;

import abccompany.database.DatabaseConnection;
import java.time.LocalDate;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
//import java.util.Date;

/**
 *
 * @author DELL
 */
public class HallAvailabilityCheck {
   public boolean isHallAvailable(int hallId, LocalDate startDate, LocalDate endDate) {
    try {
        Connection con = DatabaseConnection.getConnection();
        String sql = "SELECT COUNT(*) FROM booking WHERE idHall = ? AND startDate <= ? AND endDate >= ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, hallId);
        ps.setDate(2, java.sql.Date.valueOf(startDate.atStartOfDay().toLocalDate()));
        ps.setDate(3, java.sql.Date.valueOf(endDate.atStartOfDay().toLocalDate()));
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int overlapCount = rs.getInt(1);
            JOptionPane.showMessageDialog(null, "Hall is available");
            return overlapCount == 0;
            // Return true if no overlapping bookings found
            
        }
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Unavailable");
    }
    
    return false; // Return false in case of any exception or error
}

    
}
