package com.example.springcrud.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.springcrud.config.GlobalExceptionHandler;
import com.example.springcrud.exception.StudentNotFoundException;
import com.example.springcrud.model.Student;
import com.example.springcrud.service.StudentService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(StudentController.class)
@Import(GlobalExceptionHandler.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Test
    void shouldGetAllStudents() throws Exception {
        when(studentService.getAllStudents()).thenReturn(List.of(new Student(1L, "Ivan", "ivan@example.com", 2)));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Ivan"));
    }

    @Test
    void shouldGetStudentById() throws Exception {
        when(studentService.getStudentById(1L)).thenReturn(new Student(1L, "Ivan", "ivan@example.com", 2));

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("ivan@example.com"));
    }

    @Test
    void shouldCreateStudent() throws Exception {
        when(studentService.createStudent(any(Student.class)))
                .thenReturn(new Student(1L, "Maria", "maria@example.com", 1));

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Maria\",\"email\":\"maria@example.com\",\"course\":1}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Maria"));
    }

    @Test
    void shouldUpdateStudent() throws Exception {
        when(studentService.updateStudent(any(Long.class), any(Student.class)))
                .thenReturn(new Student(1L, "Petar", "petar@example.com", 3));

        mockMvc.perform(put("/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Petar\",\"email\":\"petar@example.com\",\"course\":3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Petar"));
    }

    @Test
    void shouldDeleteStudent() throws Exception {
        doNothing().when(studentService).deleteStudent(1L);

        mockMvc.perform(delete("/students/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturnNotFoundWhenMissingStudent() throws Exception {
        when(studentService.getStudentById(100L)).thenThrow(new StudentNotFoundException(100L));

        mockMvc.perform(get("/students/100"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Student with id 100 was not found"));
    }

    @Test
    void shouldReturnBadRequestWhenValidationFails() throws Exception {
        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"email\":\"invalid\",\"course\":0}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }
}
