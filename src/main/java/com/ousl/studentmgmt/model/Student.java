package com.ousl.studentmgmt.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// @Entity: this class is mapped to a database table called "student".
@Entity
public class Student {

    // Primary key. The database generates it automatically (1, 2, 3, ...).
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Validation rules: a request with a blank name or a bad email is rejected with HTTP 400.
    @NotBlank
    private String name;

    @NotBlank
    @Email
    private String email;

    private String course;

    // JPA needs a no-argument constructor.
    protected Student() {
    }

    public Student(String name, String email, String course) {
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setCourse(String course) { this.course = course; }
}
