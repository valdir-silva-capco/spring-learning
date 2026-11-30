package com.valdir.spring_learning;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.valdir.spring_learning.dto.PersonRequest;
import com.valdir.spring_learning.dto.PersonResponse;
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

    @GetMapping ("/person") 
    public Person getPerson() {
        return new Person("John", 30);
    }

    @PostMapping ("/person")
    public PersonResponse createPerson(
        @RequestBody @Valid PersonRequest request
    ) {
        return personService.createPerson(request);
    }

    @GetMapping ("/people")
    public List<Person> getPeople() {
        return personService.getAllPeople();
    }

    @GetMapping ("/people/search")
    public Person findByName(
        @RequestParam String name
    ) {
        return personService.getByName(name)
            .orElseThrow(() -> new RuntimeException("Person not found"));
    }
}
