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
<<<<<<< HEAD
        String sql = "INSERT INTO payments (booking_id, method, paid_amount, paid_at, status) VALUES(?,?, ?, ?, ?)";
=======
        String sql = "INSERT INTO payments(booking_id, amount, method, paid_at, status) VALUES(?, ?, ?, ?, ?)";
>>>>>>> 22ba94745642f7b634715e1e098ba01fa4177aab
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, payment.getBookingId());
<<<<<<< HEAD
            ps.setString(2, payment.getPaymentMethod());
            ps.setDouble(3, payment.getAmount());
            ps.setTimestamp(4, payment.getPaidAt());
            ps.setString(5, payment.getStatus());
            
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        } 
=======
            ps.setDouble(2, payment.getAmount());
            ps.setString(3, payment.getPaymentMethod());
            ps.setTimestamp(4, payment.getPaidAt());
            ps.setString(5, payment.getStatus());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
>>>>>>> 22ba94745642f7b634715e1e098ba01fa4177aab
        return false;
    }
}
