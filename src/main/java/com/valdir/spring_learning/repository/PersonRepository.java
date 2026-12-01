package com.valdir.spring_learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.valdir.spring_learning.entity.Person;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Long> {
    Optional<Person> findByName(String name);
    @Query ("""
            select p
            from Person p
            where p.age > :age
        """
    )
    List<Person> findAdults(@Param ("age") int age);
}
