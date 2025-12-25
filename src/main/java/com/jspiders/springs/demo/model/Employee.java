package com.jspiders.springs.demo.model;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component //bean replace
public class Employee {

    private int id;
    private String name;        // ✅ ADD THIS
    private double salary;
    private ContactInfo contact;
    private Address address;

    // Constructor injection
    @Autowired
    public Employee(ContactInfo contact) {
        this.contact = contact;
    }

    // ----- getters & setters -----

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {    // ✅ ADD THIS
        return name;
    }

    public void setName(String name) {   // ✅ ADD THIS
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public ContactInfo getContact() {
        return contact;
    }

    public void setContact(ContactInfo contact) {
        this.contact = contact;
    }

    public Address getAddress() {
        return address;
    }
      @Autowired
    public void setAddress(Address address) {
        this.address = address;
    }
}
