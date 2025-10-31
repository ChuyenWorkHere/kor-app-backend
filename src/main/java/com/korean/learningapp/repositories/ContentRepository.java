package com.korean.learningapp.repositories;

import com.korean.learningapp.entities.Content;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContentRepository extends JpaRepository<Content, Long> {

    @Query("SELECT c FROM Content c WHERE c.lesson.lessonSlug = :lessonSlug ORDER BY c.orderNo")
    List<Content> findAllContentByLessonSlug(String lessonSlug);

    Integer countByLesson_LessonSlug(String lessonSlug);

    List<Content> findAllByLesson_LessonSlug(String lessonSlug);

    List<Content> findAllByLesson_LessonId(Long lessonId);
}
