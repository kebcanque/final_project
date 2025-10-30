/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author Admin
 */
public class Costumer implements Serializable{
    private String costumerId;
    private String name;
    private String reservedate;
    private String pickupdate;
    private String status;    
    private static final long serialVersionUID = 1L; 

    public Costumer(){
    this.status = "Pending";
    setReservedate();
            
    }
    
    
    
    public String getCostumerId() {
        return costumerId;
    }

    public void setCostumerId(String costumerId) {
        this.costumerId = costumerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReservedate() {
        return reservedate;
    }

    public void setReservedate() {
        LocalDate op = LocalDate.now();
        this.reservedate = op.toString();
    }

    public String getPickupdate() {
        return pickupdate;
    }

    public void setPickupdate(String piclupdate) {
        this.pickupdate = piclupdate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Costumer{" + "costumerId=" + costumerId + ", name=" + name + ", reservedate=" + reservedate + ", pickupdate=" + pickupdate + ", status=" + status + '}';
    }
    
    
}
