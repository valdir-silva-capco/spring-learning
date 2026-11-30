package com.valdir.spring_learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.valdir.spring_learning.entity.Person;

import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Long> {
    Optional<Person> findByName(String name);
}
