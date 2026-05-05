package com.example.springcrud;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.example.springcrud.controller.StudentController;
import com.example.springcrud.repository.StudentRepository;
import com.example.springcrud.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringcrudApplicationTests {

    @Autowired
    private StudentController studentController;

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void contextLoads() {
        assertNotNull(studentController);
        assertNotNull(studentService);
        assertNotNull(studentRepository);
    }
}
