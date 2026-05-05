package com.example.springcrud.config;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.springcrud.exception.StudentNotFoundException;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class GlobalExceptionHandlerTest {

    @Test
    void shouldHandleStudentNotFound() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        ResponseEntity<Map<String, String>> response =
                handler.handleStudentNotFound(new StudentNotFoundException(15L));

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Student with id 15 was not found", response.getBody().get("error"));
    }
}
