package com.example.springcrud.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.springcrud.model.Student;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InMemoryStudentRepositoryTest {

    private InMemoryStudentRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryStudentRepository();
    }

    @Test
    void shouldSaveAndFindById() {
        Student saved = repository.save(new Student(null, "Ivan", "ivan@example.com", 2));

        assertTrue(saved.getId() > 0);
        assertTrue(repository.findById(saved.getId()).isPresent());
    }

    @Test
    void shouldReturnAllStudentsOrderedById() {
        repository.save(new Student(null, "B", "b@example.com", 1));
        repository.save(new Student(null, "A", "a@example.com", 2));

        List<Student> students = repository.findAll();

        assertEquals(2, students.size());
        assertTrue(students.get(0).getId() < students.get(1).getId());
    }

    @Test
    void shouldDeleteById() {
        Student saved = repository.save(new Student(null, "Maria", "maria@example.com", 3));

        repository.deleteById(saved.getId());

        assertFalse(repository.findById(saved.getId()).isPresent());
    }
}
