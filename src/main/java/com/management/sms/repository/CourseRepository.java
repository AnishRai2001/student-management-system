package com.management.sms.repository;

import com.management.sms.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByNameContainingIgnoreCase(String name);

    @Query("SELECT c FROM Course c JOIN c.students s WHERE s.id = :stuId")
    List<Course> findAllByStuId(Long stuId);

    @Query("SELECT c FROM Course c JOIN c.topics t WHERE LOWER(t) LIKE LOWER(CONCAT('%', :topic, '%'))")
    List<Course> findAllByTopic(String topic);
}
