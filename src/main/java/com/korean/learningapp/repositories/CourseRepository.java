package com.korean.learningapp.repositories;

import com.korean.learningapp.entities.Content;
import com.korean.learningapp.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    boolean existsByCourseSlug(String courseSlug);
}
