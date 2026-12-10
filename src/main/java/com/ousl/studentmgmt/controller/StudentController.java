package com.ousl.studentmgmt.controller;

import java.util.List;

import com.ousl.studentmgmt.model.Student;
import com.ousl.studentmgmt.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import com.ousl.studentmgmt.dto.StudentRequest;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repository;

    // Constructor injection: Spring passes in the repository it created.
    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // READ all:  GET /api/students
    @GetMapping
    public List<Student> list() {
        return repository.findAll();
    }

    // READ one:  GET /api/students/1
    @GetMapping("/{id}")
    public Student get(@PathVariable Long id) {
        return find(id);
    }

    // CREATE:  POST /api/students   (JSON body)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@Valid @RequestBody StudentRequest request) {
        Student student = new Student(request.name(), request.email(), request.course());
        return repository.save(student);
    }

    // UPDATE:  PUT /api/students/1   (JSON body)
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        Student student = find(id);
        student.setName(request.name());
        student.setEmail(request.email());
        student.setCourse(request.course());
        return repository.save(student);
    }
    
    // DELETE:  DELETE /api/students/1
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        repository.delete(find(id));
    }

    private Student find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student " + id + " not found"));
    }
}
