package com.valdir.spring_learning.service.impl;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.valdir.spring_learning.dto.*;
import com.valdir.spring_learning.entity.*;
import com.valdir.spring_learning.exception.PersonNotFoundException;

import jakarta.transaction.Transactional;

import com.valdir.spring_learning.repository.PersonRepository;
import com.valdir.spring_learning.service.PersonService;

import java.util.List;

@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override 
    @Transactional 
    public PersonResponse createPerson(
        PersonRequest request
    ) {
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
        
        return toResponse(savedPerson);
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
                    .map(this::toResponse);
    }

    @Transactional 
    public void testLazyLoading() {
        List<Person> people = personRepository.findAll();

        System.out.println("People count: " + people.size());

        people.forEach(person ->
                System.out.println(
                        person.getAddresses().size()
                )
        );
    }

    @Override
    public List<PersonResponse> findAdults(Integer age) {
        return personRepository
                .findAdults(age)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PersonResponse toResponse(
        Person person
    ) {
        return new PersonResponse(
            person.getId(),
            person.getName(),
            person.getAge()
        );
    }
}
