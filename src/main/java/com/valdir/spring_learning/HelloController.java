package com.valdir.spring_learning;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.valdir.spring_learning.dto.PersonRequest;
import com.valdir.spring_learning.dto.PersonResponse;
import com.valdir.spring_learning.entity.Person;
import com.valdir.spring_learning.service.PersonService;

import jakarta.validation.Valid;

@RestController 
public class HelloController {

    private final PersonService personService;

    public HelloController(PersonService personService) {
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
}
