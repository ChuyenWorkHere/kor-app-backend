package com.korean.learningapp.repositories;

import com.korean.learningapp.entities.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    @Query("SELECT s \n" +
            " FROM Subscription s \n" +
            " WHERE s.user.userId = :userId AND s.plan.planId = :planId")
    Optional<Subscription> findByUserAndPlan(Long userId, Long planId);

    @Query("SELECT s \n" +
            " FROM Subscription s \n" +
            " WHERE s.user.userId = :userId")
    Optional<Subscription> findByUser(Long userId);

}
