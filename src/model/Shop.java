/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author User
 */
public class Shop implements Serializable{
     private String code;
    private String item_description;
    private String ordered_date;
    private String arrived_date;
    private String status;    
    private static final long serialVersionUID = 1L;
    
    public Shop() {        
        this.status = "Pending"; //set default to pending
        setOrdered_date();
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getItem_description() {
        return item_description;
    }

    public void setItem_description(String item_description) {
        this.item_description = item_description;
    }

    public String getOrdered_date() {
        return ordered_date;
    }

    public void setOrdered_date() {
        LocalDate now = LocalDate.now();
        this.ordered_date = now.toString();
    }

    public String getArrived_date() {
        return arrived_date;
    }

    public void setArrived_date(String arrived_date) {
        this.arrived_date = arrived_date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Shop{" + "code=" + code + ", item_description=" + item_description + ", ordered_date=" + ordered_date + ", arrived_date=" + arrived_date + ", status=" + status + '}';
    }          
}
