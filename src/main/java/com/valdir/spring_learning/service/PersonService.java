package com.valdir.spring_learning.service;

import com.valdir.spring_learning.Person;
import com.valdir.spring_learning.dto.PersonRequest;
import com.valdir.spring_learning.dto.PersonResponse;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PersonService {
    PersonResponse createPerson(PersonRequest request);
    List<Person> getAllPeople();
    Person getByName(String name);
    Page<PersonResponse> getPeople(Pageable pageable);
}
 