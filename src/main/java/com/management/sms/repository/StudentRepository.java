package com.management.sms.repository;

import com.management.sms.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStuCode(String stuCode);

    Optional<Student> findByStuCodeAndDob(String stuCode, LocalDate dob);

    List<Student> findByNameContainingIgnoreCase(String name);

    boolean existsByStuCode(String stuCode);

    @Query("SELECT s FROM Student s JOIN s.courses c WHERE c.id = :courseId")
    List<Student> findAllByCourseId(Long courseId);
}
