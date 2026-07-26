package com.example.collectionsexample;

public class Customer {
    public int id;
    public String name;

    Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }
    //hashcode and equals method are used to compare the objects based on the values of the fields rather than the reference of the object.
    // if we do not override the hashcode and equals method then it will compare the reference
    // of the object rather than the values of the fields.
    public int hashCode() {
        return id; // This is a simple hash code implementation based on the id field

    }

    public boolean equals(Object other) {
        if (this == other) return true; // Check if they are the same object in memory
        if (other == null || getClass() != other.getClass()) return false; // Check if the other object is null or of a different class
        Customer customer = (Customer) other; // Cast the other object to Customer
        return id == customer.id && name.equals(customer.name); // Compare the id and name fields for equality
    }
    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
