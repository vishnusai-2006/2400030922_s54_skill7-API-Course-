package com.klu.skill7.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.skill7.entity.Course;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByTitleContainingIgnoreCase(String title);

}