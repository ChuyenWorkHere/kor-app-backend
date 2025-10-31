package com.korean.learningapp.entities;

import com.korean.learningapp.enums.PlanType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "subscription_plan")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubscriptionPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long planId;

    private String name;
    private String description;

    private Double price;
    private Integer durationDays;

    @Enumerated(EnumType.STRING)
    private PlanType planType;
}
