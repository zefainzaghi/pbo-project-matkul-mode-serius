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
public class Payment {
    private int id;
    private int bookingId;
    private double amount;
    private String paymentMethod;
    private Timestamp paidAt;
    private String status;

    public Payment() {}

    public Payment(int id, int bookingId, double amount, String paymentMethod, Timestamp paidAt, String status) {
        this.id = id;
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paidAt = paidAt;
        this.status = status;
    }

    public int getId(){
        return id;
    }

    public int getBookingId(){
        return bookingId;
    }

    public double getAmount(){
        return amount;
    }

    public String getPaymentMethod(){
        return paymentMethod;
    }

    public Timestamp getPaidAt(){
        return paidAt;
    }

    public String getStatus(){
        return status;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setBookingId(int bookingId){
        this.bookingId = bookingId;
    }

    public void setAmount(double amount){
        this.amount = amount;
    }

    public void setPaymentMethod(String paymentMethod){
        this.paymentMethod = paymentMethod;
    }

    public void setPaidAt(Timestamp paidAt){
        this.paidAt = paidAt;
    }

    public void setStatus(String status){
        this.status = status;
    }
}
