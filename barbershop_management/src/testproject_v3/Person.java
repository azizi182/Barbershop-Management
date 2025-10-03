/*
 *
 */
package testproject_v3;

class Person {
    private String name;
    private int id;
    private String phone;
    private String type;
    
    public Person() {
    }
    
    public Person(String name, int id, String phone, String type) {
        this.name = name;
        this.id = id;
        this.phone = phone;
        this.type = type;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getID() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    public String toString() {
        return String.format("Name : %s \nPhone: %s \nID : %d", name, phone, id);
    }
    
}