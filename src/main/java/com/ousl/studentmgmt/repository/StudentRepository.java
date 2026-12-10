package com.ousl.studentmgmt.repository;

import com.ousl.studentmgmt.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

// No code needed: JpaRepository already provides save, findAll, findById, deleteById, ...
// Spring generates the implementation at startup.
public interface StudentRepository extends JpaRepository<Student, Long> {
}
