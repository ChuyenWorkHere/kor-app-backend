package com.korean.learningapp.repositories;

import com.korean.learningapp.entities.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {

    @Query("SELECT l FROM Lesson l WHERE l.course.courseId = :courseId")
    List<Lesson> findAllByCourseId(@Param("courseId") Long courseId);

    @Query("SELECT l FROM Lesson l WHERE l.course.courseSlug = :courseSlug")
    List<Lesson> findAllByCourseSlug(@Param("courseSlug") String courseSlug);

    @Query("SELECT l FROM Lesson l WHERE l.lessonSlug = :lessonSlug")
    Optional<Lesson> findLessonByLessonSlug( @Param("lessonSlug") String lessonSlug);

    boolean existsByLessonSlug(String lessonSlug);

}
