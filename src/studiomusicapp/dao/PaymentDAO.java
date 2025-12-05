/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studiomusicapp.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import studiomusicapp.model.Payment;
/**
 *
 * @author MyBook Hype AMD
 */
public class PaymentDAO {
    public ArrayList<Payment> getAll(){
        ArrayList<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM payments";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                list.add(new Payment(
                    rs.getInt("id"),
                    rs.getInt("bookingId"),
                    rs.getDouble("amount"),
                    rs.getString("payment_method"),
                    rs.getTimestamp("paidAt"),
                    rs.getString("status")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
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
