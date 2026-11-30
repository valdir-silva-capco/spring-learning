package com.valdir.spring_learning.dto;

import jakarta.validation.constraints.*;

public record PersonRequest (
    @NotBlank(message = "Name is required")
    String name,
    @Min(value = 1, message = "Age must be greater than 0")
    @Max(value = 120, message = "Age must be less than or equal to 120")
    int age
) {
}
