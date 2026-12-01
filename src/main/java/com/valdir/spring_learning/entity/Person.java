package com.valdir.spring_learning.entity;

import java.util.*;

import jakarta.persistence.*;

@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;

    @OneToMany(
        mappedBy = "person",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    private List<Address> addresses = new ArrayList<>();

    public Person() {
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void addAddress(
        Address address
    ) {
        addresses.add(address);
        address.setPerson(this);
    }

    public void removeAddress(
        Address address
    ) {
        addresses.remove(address);
        address.setPerson(null);
    }

    public List<Address> getAddresses() {
        return addresses;
    }
}
