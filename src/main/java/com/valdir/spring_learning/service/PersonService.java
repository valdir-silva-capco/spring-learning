package com.valdir.spring_learning.service;

import com.valdir.spring_learning.Person;

import java.util.List;

public interface PersonService {
    Person createPerson(Person person);
    List<Person> getAllPeople();
}
 