package com.ousl.studentmgmt.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Optional;

import com.ousl.studentmgmt.model.Student;
import com.ousl.studentmgmt.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    private static final String BODY = """
            {"name":"Nimal","email":"nimal@example.com","course":"SE"}
            """;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentRepository repository;

    private final Student student = new Student("Nimal", "nimal@example.com", "SE");

    @Test
    void listReturnsStudents() throws Exception {
        when(repository.findAll()).thenReturn(List.of(student));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Nimal"));
    }

    @Test
    void getReturnsStudent() throws Exception {
        when(repository.findById(1L)).thenReturn(Optional.of(student));

        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("nimal@example.com"));
    }

    @Test
    void getUnknownIdReturns404() throws Exception {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/students/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createReturns201() throws Exception {
        when(repository.save(any(Student.class))).thenReturn(student);

        mockMvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Nimal"));
    }

    @Test
    void createWithBadEmailReturns400() throws Exception {
        mockMvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"x\",\"email\":\"bad\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateReturnsUpdatedStudent() throws Exception {
        when(repository.findById(1L)).thenReturn(Optional.of(student));
        when(repository.save(any(Student.class))).thenReturn(student);

        mockMvc.perform(put("/api/students/1").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.course").value("SE"));
    }

    @Test
    void deleteReturns204() throws Exception {
        when(repository.findById(1L)).thenReturn(Optional.of(student));

        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isNoContent());
    }
}