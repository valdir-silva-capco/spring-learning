package com.valdir.spring_learning.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.valdir.spring_learning.dto.PersonRequest;
import com.valdir.spring_learning.dto.PersonResponse;
import com.valdir.spring_learning.entity.Address;
import com.valdir.spring_learning.entity.Person;
import com.valdir.spring_learning.exception.PersonNotFoundException;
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
    public PersonResponse createPerson(PersonRequest request) {
        Person person = new Person(
            request.name(),
            request.age()
        );

        person.addAddress(
            new Address("Av. Paulista")
        );
            
            
        person.addAddress(
            new Address("Rua Augusta")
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
    public Person getByName(String name) {
        return personRepository
                .findByName(name)
                .orElseThrow(() -> new PersonNotFoundException(
                    "Person with name " + name + " not found"
                ));
    }

    @Override
    public Page<PersonResponse> getPeople(Pageable pageable) {
        return personRepository.findAll(pageable)
                .map(person -> new PersonResponse(
                    person.getId(),
                    person.getName(),
                    person.getAge()
                ));
    }

}
