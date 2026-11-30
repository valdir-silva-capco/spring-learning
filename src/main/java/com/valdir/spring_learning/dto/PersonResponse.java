package com.valdir.spring_learning.dto;

public record PersonResponse (
    Long id,
    String name,
    int age
) {}
