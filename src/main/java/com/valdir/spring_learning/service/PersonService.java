package com.valdir.spring_learning.service;

import com.valdir.spring_learning.dto.*;
import com.valdir.spring_learning.entity.Person;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PersonService {
    PersonResponse createPerson(PersonRequest request);
    List<Person> getAllPeople();
    Person getByName(String name);
    Page<PersonResponse> getPeople(Pageable pageable);
    void testLazyLoading();
    List<PersonResponse> findAdults(Integer age);
}
 