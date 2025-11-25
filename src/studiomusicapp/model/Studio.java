/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studiomusicapp.model;

/**
 *
 * @author MyBook Hype AMD
 */
public class Studio {
    private int id;
    private String name;
    private double pricePerHour;
    private String description;
    private String status;

    public Studio() {}

    public Studio(int id, String name, double pricePerHour, String description, String status) {
        this.id = id;
        this.name = name;
        this.pricePerHour = pricePerHour;
        this.description = description;
        this.status = status;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public double getPricePerHour(){
        return pricePerHour;
    }

    public String getDescription(){
        return description;
    }

    public String getStatus(){
        return status;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setPricePerHour(double pricePerHour){
        this.pricePerHour = pricePerHour;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public void setStatus(String status){
        this.status = status;
    }
    
}
