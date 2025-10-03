/*
 * 
 */
package testproject_v3;

import java.util.Date;


public class Customer extends Person {
    public Customer() {
    }

    public Customer(String name, int id, String phone) {
        super(name, id, phone, "Customer");
    }
}
