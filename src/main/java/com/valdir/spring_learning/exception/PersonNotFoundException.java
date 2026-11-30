package com.valdir.spring_learning.exception;

public class PersonNotFoundException
        extends RuntimeException {

    public PersonNotFoundException(
            String message
    ) {
        super(message);
    }
}