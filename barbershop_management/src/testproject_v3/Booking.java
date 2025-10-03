/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testproject_v3;
import java.util.Random;
/**
 *
 * @author IrzaS
 */
public class Booking {
    private Person staff = new Staff();
    private Person customer = new Customer();
    private String date;
    private String time;
    private String packg;
    private int bookingID;
    private double price;
    private Random rand = new Random();
    
    public Booking() {
        
    }
    
    public Booking(Person customer, Person staff, String packg, String time, int id) {
        this.customer = customer;
        this.staff = staff;
        this.packg = packg;
        this.time = time;
        bookingID = id;
    }
    
    public String getPackage() {
        return packg;
    }
    
    public void setPackage(String packg) {
        this.packg = packg;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getID() {
        return bookingID;
    }

    public void setID(int id) {
        bookingID = id;
    }

    public int getCustomerID() {
        return customer.getID();
    }

    public int getStaffID() {
        return staff.getID();
    }
    
    public double calcPrice(){
        
        if("A".equals(packg)){
            
            price = 10 * 1.06 ;
        }
        if("B".equals(packg)){
            
            price = 20 * 1.06 ;
        }
        if("C".equals(packg)){
            
            price = 40 * 1.06 ;
        }
        return price ;
    }
    
    public String toString() {
        return String.format("-------------------------------------------------"
                            + "\nBOOKING ID: %d \nNAME: %s \nPHONE: %s \nCUSTOMER ID: %s \nBARBER: %s \nDATE: %s \nTIME: %s \nPACKAGE: %s \nTOTAL: RM%.2f \n%s", bookingID, customer.getName(), customer.getPhone(), customer.getID(), staff.getName(), date, time, packg, calcPrice()
                            , "-------------------------------------------------");
    }

}
