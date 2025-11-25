/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studiomusicapp.dao;
import java.sql.*;
import java.util.ArrayList;
import studiomusicapp.model.Studio;
/**
 *
 * @author MyBook Hype AMD
 */
public class StudioDAO {
    public ArrayList<Studio> getAll(){
        ArrayList<Studio> list = new ArrayList<>();
        String sql = "SELECT * FROM studios";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                list.add(new Studio(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price_per_hour"),
                    rs.getString("description"),
                    rs.getString("status")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(Studio studio){
        String sql = "INSERET INTO studios(name, price_per_hour, description, status) VALUES(?, ?, ?, ?)";
        try{
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, studio.getName());
            ps.setDouble(2, studio.getPricePerHour());
            ps.setString(3, studio.getDescription());
            ps.setString(4, studio.getStatus());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();    
        }
        return false;
    }
}
