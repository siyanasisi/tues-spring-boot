package com.example.springcrud.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StudentNotFoundExceptionTest {

    @Test
    void shouldCreateProperMessage() {
        StudentNotFoundException ex = new StudentNotFoundException(12L);
        assertEquals("Student with id 12 was not found", ex.getMessage());
    }
}
