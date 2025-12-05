/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studiomusicapp.model;
import java.sql.Timestamp;
/**
 *
 * @author MyBook Hype AMD
 */
public class Booking {
    private int id;
    private int userId;
    private int studioId;
    private Timestamp startTime;
    private Timestamp endTime;
    private double totalPrice;
    private String status;
    private String userName;
    private String studioName;
    private String email;

    public Booking(){}

    public Booking(int id, int userId, int studioId, Timestamp startTime, Timestamp endTime, double totalPrice, String status) {
        this.id = id;
        this.userId = userId;
        this.studioId = studioId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public int getId(){
        return id;
    }

    public int getUserId(){
        return userId;
    }

    public int getStudioId(){
        return studioId;
    }

    public Timestamp getStartTime(){
        return startTime;
    }

    public Timestamp getEndTime(){
        return endTime;
    }

    public double getTotalPrice(){
        return totalPrice;
    }

    public String getStatus(){
        return status;
    }
    
    public String getUserName(){
        return userName;
    }

    public String getStudioName(){
        return studioName;
    }
    
    public String getEmail(){
        return email;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setUserId(int userId){
        this.userId = userId;
    }

    public void setStudioId(int studioId){
        this.studioId = studioId;
    }

    public void setStartTime(Timestamp startTime){
        this.startTime = startTime;
    }

    public void setEndTime(Timestamp endTime){
        this.endTime = endTime;
    }

    public void setTotalPrice(double totalPrice){
        this.totalPrice = totalPrice;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public void setUserName(String userName){
        this.userName = userName;
    }

    public void setStudioName(String studioName){
        this.studioName = studioName;
    }
    
    public void setEmail(String email){
        this.email = email;
    }
}
