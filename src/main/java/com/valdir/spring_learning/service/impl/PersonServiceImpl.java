package com.valdir.spring_learning.service.impl;

import org.springframework.stereotype.Service;
import com.valdir.spring_learning.Person;
import com.valdir.spring_learning.service.PersonService;
import com.valdir.spring_learning.repository.PersonRepository;

import java.util.List;

@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override 
    public Person createPerson(Person person) {
        return personRepository.save(person);
    }

    @Override
    public List<Person> getAllPeople() {
        return personRepository.findAll();
    }
}
