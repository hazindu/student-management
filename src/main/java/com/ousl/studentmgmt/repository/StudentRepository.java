package com.ousl.studentmgmt.repository;

import com.ousl.studentmgmt.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository already gives us save, find and delete methods.
public interface StudentRepository extends JpaRepository<Student, Long> {
}
