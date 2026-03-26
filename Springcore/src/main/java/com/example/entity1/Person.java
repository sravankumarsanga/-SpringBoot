package com.example.entity1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Person {

    @Value("${person.id}")
    private int id;

    @Value("${person.name}")
    private String name;

    private Address address;

    public Person() {}

    // Let Spring inject Address automatically
    @org.springframework.beans.factory.annotation.Autowired
    public void setAddress(Address address) {
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return "Person [id=" + id + ", name=" + name + ", address=" + address + "]";
    }
}
