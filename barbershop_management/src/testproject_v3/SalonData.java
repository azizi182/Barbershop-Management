/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testproject_v3;
import java.util.ArrayList;
/**
 *
 * @author IrzaS
 */
public class SalonData {
    private ArrayList<Booking> bookings = new ArrayList<Booking>();
    private ArrayList<Person> persons = new ArrayList<Person>();

    public SalonData() {}

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }
    
    public void addBooking(int custID, int staffID, String packg, String time, int id) {
        Person cust = getPerson(custID);
        Person staff = getPerson(staffID);
        Booking booking = new Booking(cust, staff, packg, time, id);
        bookings.add(booking);
    }

    public boolean removeBooking(int bookingId) {
        for (Booking booking : bookings) {
            if (booking.getID() == bookingId) {
                bookings.remove(booking);
                return true;
            }
        }
        return false;
    }

    public String getBookingData(int index) {
        return bookings.get(index).toString();
    }
    
    public ArrayList<String> getBookingIds() {
        ArrayList<String> ids = new ArrayList<String>();
        
        for (Booking booking:bookings) {
            ids.add("Booking " + booking.getID());
        }
        
        return ids;
    }
    
    public void addCustomer(String name, int id, String phone) {
        Person cust = new Customer(name, id, phone);
        persons.add(cust);
    }
    
    public void addStaff(String name, int id, String phone) {
        Person staff = new Staff(name, id, phone);
        
        persons.add(staff);
    }

    public boolean removePerson(int id) {
        for (Person person : persons) {
            if (person.getID() == id) {
                persons.remove(person);
                return true;
            }
        }
        return false;
    }

    public ArrayList<String> getStaffNames() {
        ArrayList<String> names = new ArrayList<String>();
        
        for (Person person:persons) {
            if (person.getType().equals("Staff")) {
                names.add(person.getName());
            }
        }
        if (names.isEmpty()) {
            return null;
        } else {       
            return names;
        }
    }
    
    public ArrayList<String> getCustomerNames() {
        ArrayList<String> names = new ArrayList<String>();
        for (Person person:persons) {
            if (person.getType().equals("Customer")) {
                names.add(person.getName());
            }
        }
        if (names.isEmpty()) {
            return null;
        } else {       
            return names;
        }
    }
    
    public int getCustomerIndex(int id) {
        int index = 0;
        
        for (Person person:persons) {
            if (person.getType().equals("Customer")) {
                if (person.getID() == id) {
                    return index;
                } else {
                    index++;
                }
            }
        }
        return index;
    }
    
    
    public int getStaffID(int index) {
        return getStaffAt(index).getID();
    }

    public String displayCustomerOf(int id) {
        int count = 1;
        String st = "";

        for (Booking booking : bookings) {
            if (booking.getStaffID() == id) {
                st += String.format("Customer %d under %s: \n%s\n\n", count, getPerson(id).getName(), booking.toString());
                count++;
            }
        }
        return st;
    }
    
    public String toString() {
        int count = 1;
        String st = "";
        
        for (Booking booking:bookings) {
            st += String.format("Customer %d: \n%s\n", count, booking.toString());
            count++;
        }
        return st;
    }
    
    public String getCustomerDetailsAt(int index) {
        return getCustomerAt(index).toString();
    }
    
    public String getStaffDetailsAt(int index) {
        return getStaffAt(index).toString();
    }

    private Person getPerson(int id) {
        for (Person person : persons) {
            if (person.getID() == id) {
                return person;
            }
        }
        return null;
    }
    
    private Person getStaffAt(int index) {
        int count = 0;

        for (Person person : persons) {
            if (person.getType().equals("Staff")) {
                if (count == index) {
                    return person;
                } else {
                    count++;
                }
            }
        }
        return null;
    }

    private Person getCustomerAt(int index) {
        int count = 0;

        for (Person person : persons) {
            if (person.getType().equals("Customer")) {
                if (count == index) {
                    return person;
                } else {
                    count++;
                }
            }
        }
        return null;
    }

    public boolean isIdDuplicate(int id) {
        for (Booking booking : bookings) {
            if (booking.getID() == id) {
                return true;
            }
        }
        for (Person person:persons) {
            if (person.getID() == id) {
                return true;
            }
        }
        return false;
    }
    
    public boolean personIsEmpty() {
        return persons.isEmpty();
    }
    
}
