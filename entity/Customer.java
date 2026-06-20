package entity;

public class Customer {
    private String name;
    private float id;
    private String email;
    private String phone;

    public Customer() {}

    public Customer(String name, float id, String email, String phone) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.phone = phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(float id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public float getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void showCustomer() {
        System.out.println("Customer name: " + name);
        System.out.println("Customer id: " + id);
        System.out.println("Customer email: " + email);
        System.out.println("Customer phone: " + phone);
    }
}