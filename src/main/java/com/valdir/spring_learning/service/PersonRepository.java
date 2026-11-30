package com.valdir.spring_learning.service;

import org.springframework.stereotype.Repository;
import com.valdir.spring_learning.Person;

import java.util.ArrayList;
import java.util.List;

@Repository 
public class PersonRepository {

    private final List<Person> people = new ArrayList<>();

    public Person save(Person person) {
        people.add(person);
        return person;
    }

    public List<Person> findAll() {
        return people;
    }

}
