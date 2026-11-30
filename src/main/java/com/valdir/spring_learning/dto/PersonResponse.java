package com.valdir.spring_learning.dto;

public class PersonResponse {
    
    private Long id;
    private String name;
    private int age;

    public PersonResponse() {
    }

    public PersonResponse(Long id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
