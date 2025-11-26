/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studiomusicapp.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import studiomusicapp.model.Payment;
/**
 *
 * @author MyBook Hype AMD
 */
public class PaymentDAO {
    public boolean insert(Payment payment){
        String sql = "INSERT INTO payments (booking_id, method, paid_amount, paid_at, status) VALUES(?,?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, payment.getBookingId());
            ps.setString(2, payment.getPaymentMethod());
            ps.setDouble(3, payment.getAmount());
            ps.setTimestamp(4, payment.getPaidAt());
            ps.setString(5, payment.getStatus());
            
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        } 
        return false;
    }

    
}
