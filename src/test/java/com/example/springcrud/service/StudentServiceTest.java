package com.example.springcrud.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.springcrud.exception.StudentNotFoundException;
import com.example.springcrud.model.Student;
import com.example.springcrud.repository.StudentRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student sampleStudent;

    @BeforeEach
    void setUp() {
        sampleStudent = new Student(1L, "Ivan Ivanov", "ivan@example.com", 2);
    }

    @Test
    void shouldReturnAllStudents() {
        when(studentRepository.findAll()).thenReturn(List.of(sampleStudent));

        List<Student> result = studentService.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("Ivan Ivanov", result.get(0).getName());
    }

    @Test
    void shouldReturnStudentById() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(sampleStudent));

        Student result = studentService.getStudentById(1L);

        assertEquals("ivan@example.com", result.getEmail());
    }

    @Test
    void shouldThrowWhenStudentNotFound() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class, () -> studentService.getStudentById(99L));
    }

    @Test
    void shouldCreateStudentAndResetId() {
        Student studentToCreate = new Student(100L, "Maria", "maria@example.com", 1);
        Student saved = new Student(2L, "Maria", "maria@example.com", 1);
        when(studentRepository.save(studentToCreate)).thenReturn(saved);

        Student result = studentService.createStudent(studentToCreate);

        assertEquals(2L, result.getId());
        assertNull(studentToCreate.getId());
    }

    @Test
    void shouldUpdateStudent() {
        Student studentToUpdate = new Student(null, "Petar", "petar@example.com", 3);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(sampleStudent));
        when(studentRepository.save(studentToUpdate)).thenReturn(new Student(1L, "Petar", "petar@example.com", 3));

        Student result = studentService.updateStudent(1L, studentToUpdate);

        assertEquals(1L, result.getId());
        assertEquals("Petar", result.getName());
    }

    @Test
    void shouldDeleteStudent() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(sampleStudent));

        studentService.deleteStudent(1L);

        verify(studentRepository).deleteById(1L);
    }
}
