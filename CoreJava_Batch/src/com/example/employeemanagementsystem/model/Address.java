package com.example.employeemanagementsystem.model;

import com.example.employeemanagementsystem.util.ValidationUtil;

/**
 * Address model class - Demonstrates Encapsulation
 * Represents employee's address details
 */
public class Address {

    // Private fields - Encapsulation
    private String street;
    private String city;
    private String postalCode;
    private String country;

    // Constructor
    public Address(String street, String city, String postalCode, String country) {
        setStreet(street);
        setCity(city);
        setPostalCode(postalCode);
        setCountry(country);
    }

    // Getters and Setters with validation

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        ValidationUtil.validateNotEmpty(street, "Street");
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        ValidationUtil.validateNotEmpty(city, "City");
        this.city = city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        ValidationUtil.validateNotEmpty(postalCode, "Postal Code");
        this.postalCode = postalCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        ValidationUtil.validateNotEmpty(country, "Country");
        this.country = country;
    }

    @Override
    public String toString() {
        return street + ", " + city + ", " + postalCode + ", " + country;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Address address = (Address) obj;
        return street.equals(address.street) &&
               city.equals(address.city) &&
               postalCode.equals(address.postalCode);
    }

    @Override
    public int hashCode() {
        return (street + city + postalCode).hashCode();
    }
}

