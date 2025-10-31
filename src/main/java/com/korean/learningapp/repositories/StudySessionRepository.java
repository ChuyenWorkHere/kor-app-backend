package com.korean.learningapp.repositories;

import com.korean.learningapp.entities.StudySession;
import com.korean.learningapp.entities.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface StudySessionRepository extends JpaRepository<StudySession, Long> {

    Optional<StudySession> findByUser_UserIdAndEndTimeIsNull(Long userId);

    List<StudySession> findAllByEndTimeIsNull();

    @Query("SELECT SUM(ss.durationMinutes) FROM StudySession ss" +
            " WHERE ss.user.userId = :userId" +
            " AND ss.date = CURRENT_DATE")
    Long findUserDailyDuration(@Param("userId") Long userId);

    @Query("SELECT SUM(ss.durationMinutes) FROM StudySession ss" +
            " WHERE ss.user.userId = :userId" +
            " AND MONTH(ss.date) = MONTH(CURRENT_DATE)" +
            " AND YEAR(ss.date) = YEAR(CURRENT_DATE)")
    Long findUserMonthlyDuration(@Param("userId") Long userId);

    @Query("SELECT ss.user, SUM(ss.durationMinutes) FROM StudySession ss " +
            " WHERE MONTH(ss.date) = MONTH(CURRENT_DATE) " +
            " AND YEAR(ss.date) = YEAR(CURRENT_DATE) " +
            " GROUP BY ss.user " +
            " ORDER BY SUM(ss.durationMinutes) DESC")
    List<Object[]> findTopDuration(Pageable pageable);
}
