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
import studiomusicapp.model.Booking;

/**
 *
 * @author MyBook Hype AMD
 */
public class BookingDAO {
    public ArrayList<Booking> getAll(){
        ArrayList<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                list.add(new Booking(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getInt("studio_id"),
                    rs.getTimestamp("start_time"),
                    rs.getTimestamp("end_time"),
                    rs.getDouble("total_price"),
                    rs.getString("status")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<Booking> getBookingsByUserId(int userId){
        ArrayList<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE user_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                list.add(new Booking(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getInt("studio_id"),
                    rs.getTimestamp("start_time"),
                    rs.getTimestamp("end_time"),
                    rs.getDouble("total_price"),
                    rs.getString("status")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Booking getBookingById(int id){
        String sql = "SELECT * FROM bookings WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new Booking(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getInt("studio_id"),
                    rs.getTimestamp("start_time"),
                    rs.getTimestamp("end_time"),
                    rs.getDouble("total_price"),
                    rs.getString("status")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();        
        }
        return null;
    }
    

    public boolean insert(Booking booking){
        String sql = "INSERT INTO bookings(user_id, studio_id, start_time, end_time, total_price, status) VALUES(?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, booking.getUserId());
            ps.setInt(2, booking.getStudioId());
            ps.setTimestamp(3, booking.getStartTime());
            ps.setTimestamp(4, booking.getEndTime());
            ps.setDouble(5, booking.getTotalPrice());
            ps.setString(6, booking.getStatus());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public int getLastInsertedId(){
        String sql = "SELECT LAST_INSERT_ID() as id";
        try{
            Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            if(rs.next()){
                return rs.getInt("id");
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return -1;
    }
    
    public boolean updateStatus(int bookingId, String status) {
        String sql = "UPDATE bookings SET status = ? WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, bookingId);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean delete(int id) {
        String sql = "DELETE FROM bookings WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean isStudioAvailable(int studioId, java.sql.Timestamp startTime, java.sql.Timestamp endTime) {
        String sql = "SELECT COUNT(*) as count FROM bookings WHERE studio_id = ? "
                + "AND status != 'cancelled' "
                + "AND ((start_time <= ? AND end_time > ?) OR (start_time < ? AND end_time >= ?) "
                + "OR (start_time >= ? AND end_time <= ?))";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, studioId);
            ps.setTimestamp(2, startTime);
            ps.setTimestamp(3, startTime);
            ps.setTimestamp(4, endTime);
            ps.setTimestamp(5, endTime);
            ps.setTimestamp(6, startTime);
            ps.setTimestamp(7, endTime);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("count") == 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public ArrayList<Booking> getAllWithDetails(){
        ArrayList<Booking> list = new ArrayList<>();
        String sql = "SELECT b.*, u.name as user_name, u.email as email, s.name as studio_name " +
                     "FROM bookings b " +
                     "JOIN users u ON b.user_id = u.id " +
                     "JOIN studios s ON b.studio_id = s.id " +
                     "ORDER BY b.id DESC";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                Booking booking = new Booking(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getInt("studio_id"),
                    rs.getTimestamp("start_time"),
                    rs.getTimestamp("end_time"),
                    rs.getDouble("total_price"),
                    rs.getString("status")
                );
                booking.setUserName(rs.getString("user_name"));
                booking.setEmail(rs.getString("email"));
                booking.setStudioName(rs.getString("studio_name"));
                list.add(booking);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
