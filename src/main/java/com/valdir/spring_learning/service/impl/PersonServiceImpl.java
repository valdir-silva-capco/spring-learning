package com.valdir.spring_learning.service.impl;

import org.springframework.stereotype.Service;
import com.valdir.spring_learning.Person;
import com.valdir.spring_learning.dto.PersonRequest;
import com.valdir.spring_learning.dto.PersonResponse;
import com.valdir.spring_learning.service.PersonService;
import com.valdir.spring_learning.repository.PersonRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override 
    public PersonResponse createPerson(PersonRequest request) {
        Person person = new Person(
            request.getName(),
            request.getAge()
        );

        Person savedPerson = personRepository.save(person);
        
        return new PersonResponse(
            savedPerson.getId(),
            savedPerson.getName(),
            savedPerson.getAge()
        );
    }

    @Override
    public List<Person> getAllPeople() {
        return personRepository.findAll();
    }

    @Override
    public Optional<Person> getByName(String name) {
        return personRepository.findByName(name);
    }
}
