package com.korean.learningapp.repositories;

import com.korean.learningapp.entities.Progress;
import com.korean.learningapp.enums.ProgressStatus;
import com.korean.learningapp.enums.TrackType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProgressRepository extends JpaRepository<Progress, Long> {


    @Query("SELECT p FROM Progress p WHERE p.trackType = :trackType AND p.trackId = :trackId AND p.user.userId = :userId")
    Optional<Progress> findUserProgressByType(@Param("trackType") TrackType trackType, @Param("trackId") Long trackId, @Param("userId") Long userId);

    @Modifying
    @Transactional
    @Query("UPDATE Progress p SET p.status = :status, p.percentage = :percentage WHERE p.trackType = :trackType " +
            " AND p.trackId = :trackId AND p.user.userId = :userId")
    int updateProgress(@Param("trackType") TrackType trackType,
                            @Param("trackId") Long trackId,
                            @Param("userId") Long userId,
                            @Param("status") ProgressStatus status,
                            @Param("percentage") Double percentage );

    Boolean existsByTrackTypeAndTrackIdAndUser_UserId(TrackType trackType, Long trackId, Long userId);
}
