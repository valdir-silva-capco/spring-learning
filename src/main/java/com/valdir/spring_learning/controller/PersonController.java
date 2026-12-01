package com.valdir.spring_learning.controller;

import java.util.List;

import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.valdir.spring_learning.dto.*;
import com.valdir.spring_learning.entity.Person;
import com.valdir.spring_learning.service.PersonService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping ("/api")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping ("/")
    public String hello() {
        return "Hello World!";
    }

    @GetMapping ("/hello/{name}")
    public String helloByName(
        @PathVariable String name
    ) {
        return "Hello " + name + "!";
    }

    @GetMapping ("/users/{id}")
    public String getUser(
        @PathVariable Long id
    ) {
        return "User ID: " + id;
    }

    @GetMapping ("/search")
    public String searchUser(
        @RequestParam String name,
        @RequestParam(required = false) Integer age
    ) {
        if (age == null) {
            return "Searching user: " + name;
        }

        return "Searching user: " + name + ", Age: " + age;
    }

    @PostMapping ("/people")
    public ResponseEntity<PersonResponse> createPerson(
        @Valid
        @RequestBody PersonRequest request
    ) {
        PersonResponse response = personService.createPerson(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping ("/people")
    public ResponseEntity<Page<PersonResponse>> getPeople(
        Pageable pageable
    ) {
        return ResponseEntity.ok(personService.getPeople(pageable));
    }

    @GetMapping ("/people/search")
    public Person findByName(
        @RequestParam String name
    ) {
        return personService.getByName(name);
    }

    @GetMapping ("/people/lazy")
    public void testLazyLoading(
    ) {
        personService.testLazyLoading();
    }

    @GetMapping("/people/adults")
    public ResponseEntity<List<PersonResponse>> getAdults(
        @RequestParam Integer age
    ) {
        return ResponseEntity.ok(personService.findAdults(age));
    }
}
