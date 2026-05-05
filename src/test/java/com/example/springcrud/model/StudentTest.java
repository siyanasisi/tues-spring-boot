package com.example.springcrud.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StudentTest {

    @Test
    void shouldSetAndGetFields() {
        Student student = new Student();
        student.setId(7L);
        student.setName("Georgi");
        student.setEmail("georgi@example.com");
        student.setCourse(4);

        assertEquals(7L, student.getId());
        assertEquals("Georgi", student.getName());
        assertEquals("georgi@example.com", student.getEmail());
        assertEquals(4, student.getCourse());
    }
}
