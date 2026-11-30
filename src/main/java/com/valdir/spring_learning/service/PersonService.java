package com.valdir.spring_learning.service;

import com.valdir.spring_learning.Person;

import java.util.List;
import java.util.Optional;

public interface PersonService {
    Person createPerson(Person person);
    List<Person> getAllPeople();
    Optional<Person> getByName(String name);
}
 